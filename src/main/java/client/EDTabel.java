package client;

import javafx.beans.property.*;

public class EDTabel {

    private final StringProperty naam = new SimpleStringProperty();
    private final StringProperty tijdAan = new SimpleStringProperty();
    private final StringProperty tijdUit = new SimpleStringProperty();
    private final StringProperty tijdsduur = new SimpleStringProperty();
    private final DoubleProperty energie = new SimpleDoubleProperty();
    private final DoubleProperty kosten = new SimpleDoubleProperty();

    /**
     * Constructor
     * @param naam Device
     * @param tijdAan Tijd
     * @param tijdUit Tijd uit
     * @param tijdsduur Tijdsduur
     * @param energie Verspild
     * @param kosten Prijs
     */
    public EDTabel(String naam, String tijdAan, String tijdUit,
                   String tijdsduur, double energie, double kosten) {
        this.naam.set(naam);
        this.tijdAan.set(tijdAan);
        this.tijdUit.set(tijdUit);
        this.tijdsduur.set(tijdsduur);
        this.energie.set(energie);
        this.kosten.set(kosten);
    }

    /* ===== GETTERS (nodig voor BarChart & logica) ===== */

    public String getNaam() {
        return naam.get();
    }

    public String getTijdAan() {
        return tijdAan.get();
    }

    public String getTijdUit() {
        return tijdUit.get();
    }

    public String getTijdsduur() {
        return tijdsduur.get();
    }

    public double getEnergie() {
        return energie.get();
    }

    public double getKosten() {
        return kosten.get();
    }

    /* ===== PROPERTY GETTERS (nodig voor TableView) ===== */

    public StringProperty naamProperty() {
        return naam;
    }

    public StringProperty tijdAanProperty() {
        return tijdAan;
    }

    public StringProperty tijdUitProperty() {
        return tijdUit;
    }

    public StringProperty duurProperty() {
        return tijdsduur;
    }

    public DoubleProperty energieProperty() {
        return energie;
    }

    public DoubleProperty kostenProperty() {
        return kosten;
    }
}
