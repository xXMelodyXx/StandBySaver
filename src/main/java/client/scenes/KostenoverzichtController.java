package client.scenes;

import client.EDTabel;
import client.MicrobitService;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import javafx.scene.control.ComboBox;
import java.time.LocalDate;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class KostenoverzichtController implements Initializable {

    @FXML private DatePicker startDatepicker;
    @FXML private DatePicker eindDatepicker;

    @FXML private TableView<EDTabel> kostenTabel;
    @FXML private TableColumn<EDTabel, String> colNaam;
    @FXML private TableColumn<EDTabel, String> colTijdAan;
    @FXML private TableColumn<EDTabel, String> colTijdUit;
    @FXML private TableColumn<EDTabel, String> colDuur;
    @FXML private TableColumn<EDTabel, Double> colEnergie;
    @FXML private TableColumn<EDTabel, Double> colKosten;

    @FXML private BarChart<String, Number> kostenBarChart;
    @FXML private CategoryAxis xAxis;
    @FXML private NumberAxis yAxis;
    @FXML private javafx.scene.control.ComboBox<String> apparaatComboBox;
    @FXML private javafx.scene.control.Button filterButton;
    private ObservableList<EDTabel> dataLijst;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // 1. Configureer de kolommen (zorg dat CellValueFactories goed staan)
        configureTable();
// 2. Koppel de lijst aan de tabel
        dataLijst = FXCollections.observableArrayList();
        kostenTabel.setItems(dataLijst);


        loadDataFromDatabase(dataLijst);
        vulApparaatComboBoxAltijd();
        vulApparaatComboBox(dataLijst);

        // 3. Start de verbinding
        MicrobitService service = new MicrobitService(dataLijst);
        Thread t = new Thread(service);
        t.setDaemon(true);
        t.start();

        // 4. Luister naar nieuwe data (database + microbit)
        dataLijst.addListener((ListChangeListener<EDTabel>) c -> {
            Platform.runLater(() -> {
                updateApparaatComboBoxBijNieuweData();
                loadChartData();
            });
        });


        // 5. Optionele styling voor de BarChart
        kostenBarChart.setAnimated(true); // Voor vloeiende overgangen
        kostenBarChart.setCategoryGap(30);
        kostenBarChart.setBarGap(1);

        System.out.println("Controller geinitialiseerd en Micro:bit service gestart.");
    }

    private void configureTable() {

            colNaam.setCellValueFactory(d -> d.getValue().naamProperty());
            colTijdAan.setCellValueFactory(d -> d.getValue().tijdAanProperty());
            colTijdUit.setCellValueFactory(d -> d.getValue().tijdUitProperty());
            colDuur.setCellValueFactory(d -> d.getValue().duurProperty());

            // Gebruik deze manier voor DoubleProperties:
            colEnergie.setCellValueFactory(d -> d.getValue().energieProperty().asObject());
            colKosten.setCellValueFactory(d -> d.getValue().kostenProperty().asObject());

            // Optioneel: Forceer de weergave van decimalen (tegen de E-5 notatie)
            colKosten.setCellFactory(column -> new TableCell<EDTabel, Double>() {
                @Override
                protected void updateItem(Double item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(String.format("€ %.6f", item));
                    }
                }
            });
        colEnergie.setCellFactory(column -> new TableCell<EDTabel, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) setText(null);
                else setText(String.format("%.6f kWh", item));
            }
        });

    }

    private void loadTableData() {
        kostenTabel.getItems().addAll(
                new EDTabel("TV", "18:00", "23:00", "5u", 0.8, 0.32),
                new EDTabel("PlayStation", "17:00", "22:00", "5u", 1.2, 0.48),
                new EDTabel("Random1", "19:00", "20:00", "4u", 3.2, 0.5),
                new EDTabel("Random2", "19:00", "20:00", "4u", 3.2, 0.5),
                new EDTabel("Random3", "19:00", "20:00", "4u", 3.2, 0.5),
                new EDTabel("Random4", "19:00", "20:00", "4u", 3.2, 0.5),
                new EDTabel("Random5", "19:00", "20:00", "4u", 3.2, 0.5)
        );
    }

    private void loadChartData() {
        kostenBarChart.getData().clear();

        // Data verzamelen
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Kosten in €");

        for (EDTabel item : kostenTabel.getItems()) {
            series.getData().add(new XYChart.Data<>(item.getNaam(), item.getKosten()));
        }

        kostenBarChart.getData().add(series);

        if (kostenBarChart.getYAxis() instanceof NumberAxis) {
            NumberAxis yAxis = (NumberAxis) kostenBarChart.getYAxis();
            yAxis.setAutoRanging(true); // Laat JavaFX zelf de kleinste schaal kiezen
            yAxis.setForceZeroInRange(false); // Zoom in op de kleine verschillen
        }
    }

    private void applyBarColors() {
        if (!kostenBarChart.getData().isEmpty()) {
            XYChart.Series<String, Number> series = kostenBarChart.getData().get(0);
            int n = series.getData().size();

            for (int i = 0; i < n; i++) {
                XYChart.Data<String, Number> data = series.getData().get(i);

                // Hue verdeling
                float hue = (360f / n) * i;
                javafx.scene.paint.Color fxColor = javafx.scene.paint.Color.hsb(hue, 0.7, 0.5);

                // Converteer naar hex string
                String hex = String.format("#%02X%02X%02X",
                        (int)(fxColor.getRed() * 255),
                        (int)(fxColor.getGreen() * 255),
                        (int)(fxColor.getBlue() * 255));

                data.getNode().setStyle("-fx-bar-fill: " + hex + "; -fx-cursor: hand;");
            }
        }
    }

    /**
     * Methode om data van database op te halen
     * @param dataLijst lijst van objects
     */
    private void loadDataFromDatabase(ObservableList<EDTabel> dataLijst) {
        database.DatabaseConnection connectNow = new database.DatabaseConnection();
        java.sql.Connection connectDB = connectNow.getConnection();

        // Query die de energiedata koppelt aan de devicenaam voor de huidige gebruiker
        String query = "SELECT d.Naam, e.TijdAan, e.TijdUit, e.Tijdsduur, e.Verspild, e.Prijs " +
                "FROM energiedata e " +
                "JOIN device d ON e.DeviceId = d.DeviceId " +
                "WHERE e.GebruikersId = " + client.Session.loggedInUserId;

        try {
            java.sql.Statement statement = connectDB.createStatement();
            java.sql.ResultSet rs = statement.executeQuery(query);

            while (rs.next()) {
                String naam = rs.getString("Naam");
                String start = rs.getTimestamp("TijdAan").toString();
                String eind = rs.getTimestamp("TijdUit").toString();
                double duurUren = rs.getDouble("Tijdsduur");
                double energie = rs.getDouble("Verspild");
                double kosten = rs.getDouble("Prijs");

                // Format
                String duurWeergave;
                if (duurUren < 0.01) {
                    double seconden = duurUren * 3600;
                    duurWeergave = String.format("%.2f sec", seconden);
                } else {
                    duurWeergave = String.format("%.4f u", duurUren);
                }

                dataLijst.add(new EDTabel(naam, start, eind, duurWeergave, energie, kosten));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    @FXML
    public void openHome(ActionEvent event) throws IOException {
        URL url = getClass().getClassLoader().getResource("fxmls/home.fxml");
        if (url == null) return; // prevent NullPointerException
        Parent root = FXMLLoader.load(url);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void openLogout(ActionEvent event) throws IOException {
        URL url = getClass().getClassLoader().getResource("fxmls/loginScreen.fxml");
        if (url == null) return; // prevent NullPointerException
        Parent root = FXMLLoader.load(url);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
    private void vulApparaatComboBox(ObservableList<EDTabel> dataLijst) {
        apparaatComboBox.getItems().clear();
        apparaatComboBox.getItems().add("Alle apparaten");

        dataLijst.stream()
                .map(EDTabel::getNaam)
                .distinct()
                .forEach(naam -> apparaatComboBox.getItems().add(naam));

        apparaatComboBox.getSelectionModel().selectFirst();
    }
    @FXML
    private void applyFilters() {

        ObservableList<EDTabel> gefilterd = FXCollections.observableArrayList();

        LocalDate start = startDatepicker.getValue();
        LocalDate eind = eindDatepicker.getValue();
        String apparaat = apparaatComboBox.getValue();

        for (EDTabel item : dataLijst) {

            LocalDate datum = null;

            String tijdAan = item.getTijdAan();

            if (tijdAan != null && tijdAan.length() >= 10) {
                datum = LocalDate.parse(tijdAan.substring(0, 10));
            }


            boolean datumOk =
                    (start == null || !datum.isBefore(start)) &&
                            (eind == null || !datum.isAfter(eind));

            boolean apparaatOk =
                    apparaat == null ||
                            apparaat.equals("Alle apparaten") ||
                            item.getNaam().equals(apparaat);

            if (datumOk && apparaatOk) {
                gefilterd.add(item);
            }
        }

        kostenTabel.setItems(gefilterd);
        loadChartData();
    }
    private void vulApparaatComboBoxAltijd() {
        apparaatComboBox.getItems().clear();
        apparaatComboBox.getItems().add("Alle apparaten");

        try {
            database.DatabaseConnection connectNow = new database.DatabaseConnection();
            java.sql.Connection connectDB = connectNow.getConnection();

            String query =
                    "SELECT Naam FROM device JOIN energiedata ON device.DeviceId = energiedata.DeviceId " +
                            "WHERE GebruikersId = " + client.Session.loggedInUserId;

            java.sql.Statement statement = connectDB.createStatement();
            java.sql.ResultSet rs = statement.executeQuery(query);

            while (rs.next()) {
                apparaatComboBox.getItems().add(rs.getString("Naam"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        apparaatComboBox.getSelectionModel().selectFirst();
    }
    private void updateApparaatComboBoxBijNieuweData() {
        String huidigeSelectie = apparaatComboBox.getValue();

        for (EDTabel item : dataLijst) {
            if (!apparaatComboBox.getItems().contains(item.getNaam())) {
                apparaatComboBox.getItems().add(item.getNaam());
            }
        }

        if (huidigeSelectie != null) {
            apparaatComboBox.getSelectionModel().select(huidigeSelectie);
        }
    }

}
