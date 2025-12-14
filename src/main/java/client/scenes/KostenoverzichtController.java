package client.scenes;
import client.EDTabel;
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
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class KostenoverzichtController implements Initializable {

    @FXML
    private DatePicker startDatepicker;

    @FXML
    private DatePicker eindDatepicker;


    @FXML
    private TableView<EDTabel> kostenTabel;

    @FXML
    private TableColumn<EDTabel, String> colNaam;

    @FXML
    private TableColumn<EDTabel, String> colTijdAan;

    @FXML
    private TableColumn<EDTabel, String> colTijdUit;

    @FXML
    private TableColumn<EDTabel, String> colDuur;

    @FXML
    private TableColumn<EDTabel, Double> colEnergie;

    @FXML
    private TableColumn<EDTabel, Double> colKosten;

    @FXML
    private BarChart<String, Number> kostenBarChart;

    @FXML
    private CategoryAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    /**
     * Copy pasted method of Erim
     * @param event
     * @throws IOException
     */
    @FXML
    public void openHome(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
                getClass().getResource("/fxmls/home.fxml")
        );
        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    /**
     * Copy pasted method of Erim
     * @param event
     * @throws IOException
     */
    @FXML
    public void openLogout(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
                getClass().getResource("/fxmls/loginScreen.fxml")
        );
        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureTable();
        loadTableData();
        //loadChartData();
    }

    private void configureTable() {
        colNaam.setCellValueFactory(data -> data.getValue().naamProperty());
        colTijdAan.setCellValueFactory(data -> data.getValue().tijdAanProperty());
        colTijdUit.setCellValueFactory(data -> data.getValue().tijdUitProperty());
        colDuur.setCellValueFactory(data -> data.getValue().duurProperty());
        colEnergie.setCellValueFactory(data -> data.getValue().energieProperty().asObject());
        colKosten.setCellValueFactory(data -> data.getValue().kostenProperty().asObject());
    }

    //dom data
    private void loadTableData() {
        kostenTabel.getItems().addAll(
                new EDTabel("TV", "18:00", "23:00", "5u", 0.8, 0.32),
                new EDTabel("PlayStation", "17:00", "22:00", "5u", 1.2, 0.48)
        );
    }

}
