package client.scenes;

import client.EDTabel;
import javafx.application.Platform;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureTable();
        loadTableData();
        loadChartData();

        // Extra ruimte tussen categorieën
        kostenBarChart.setCategoryGap(30);
        kostenBarChart.setBarGap(1);
    }

    private void configureTable() {
        colNaam.setCellValueFactory(d -> d.getValue().naamProperty());
        colTijdAan.setCellValueFactory(d -> d.getValue().tijdAanProperty());
        colTijdUit.setCellValueFactory(d -> d.getValue().tijdUitProperty());
        colDuur.setCellValueFactory(d -> d.getValue().duurProperty());
        colEnergie.setCellValueFactory(d -> d.getValue().energieProperty().asObject());
        colKosten.setCellValueFactory(d -> d.getValue().kostenProperty().asObject());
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

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Kosten per apparaat");

        for (EDTabel item : kostenTabel.getItems()) {
            series.getData().add(new XYChart.Data<>(item.getNaam(), item.getKosten()));
        }

        kostenBarChart.getData().add(series);

        // Pas automatisch kleuren toe
        Platform.runLater(this::applyBarColors);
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
}
