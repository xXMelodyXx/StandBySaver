package client;

import com.fazecast.jSerialComm.SerialPort;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import java.util.Scanner;

public class MicrobitService implements Runnable {

    private final ObservableList<EDTabel> tableData;

    public MicrobitService(ObservableList<EDTabel> tableData) {
        this.tableData = tableData;
    }

    @Override
    public void run() {
        SerialPort[] ports = SerialPort.getCommPorts();

        if (ports.length == 0) {
            System.out.println("FOUT: Geen USB-apparaten gevonden! Zit de Micro:bit erin?");
            return;
        }

        // We proberen de poort te vinden die op een Micro:bit lijkt
        SerialPort myPort = null;
        for (SerialPort p : ports) {
            System.out.println("Gevonden poort: " + p.getSystemPortName() + " (" + p.getDescriptivePortName() + ")");
            if (p.getDescriptivePortName().contains("BBC micro:bit") || p.getDescriptivePortName().contains("UART")) {
                myPort = p;
            }
        }

        // Als we geen specifieke microbit vinden, pakken we de eerste
        if (myPort == null) myPort = ports[0];

        myPort.setBaudRate(115200);
        myPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 0, 0);

        if (myPort.openPort()) {
            System.out.println("SUCCES: Verbonden met " + myPort.getSystemPortName());
        } else {
            System.out.println("FOUT: Kan poort niet openen. Staat de Arduino Serial Monitor nog open?");
            return;
        }

        try (Scanner scanner = new Scanner(myPort.getInputStream())) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                System.out.println("RAW DATA ONTVANGEN: " + line); // Dit MOET je zien in Java

                if (line.startsWith("DATA|")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 5) {
                        String naam = parts[1];
                        double uren = Double.parseDouble(parts[2]);
                        double energie = Double.parseDouble(parts[3]);
                        double kosten = Double.parseDouble(parts[4]);

                        Platform.runLater(() -> {
                            // 1. Tijdstempel van NU (voor Tijd Aan / Tijd Uit)
                            String tijdNu = java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));

                            // 2. Tijdsduur leesbaar maken (bijv. in seconden als het heel kort is)
                            String duurWeergave;
                            if (uren < 0.01) {
                                double seconden = uren * 3600;
                                duurWeergave = String.format("%.2f sec", seconden);
                            } else {
                                duurWeergave = String.format("%.4f u", uren);
                            }

                            // 3. Toevoegen aan de tabel
                            // Let op: 'energie' en 'kosten' sturen we als Double door.
                            // De tabel laat ze nu nog als 2.5E-5 zien, tenzij we ze in de klasse afronden.
                            tableData.add(new EDTabel(naam, tijdNu, tijdNu, duurWeergave, energie, kosten));

                            System.out.println("Succesvol toegevoegd: " + naam + " om " + tijdNu);
                        });
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Fout tijdens lezen: " + e.getMessage());
        }
    }
}