package co.edu.uniquindio.clinicaraul.viewController;
import co.edu.uniquindio.clinicaraul.controller.MascotaController;
import co.edu.uniquindio.clinicaraul.main;
import co.edu.uniquindio.clinicaraul.model.Consulta;
import co.edu.uniquindio.clinicaraul.model.Mascota;
import co.edu.uniquindio.clinicaraul.model.Personal;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HistorialConsultasViewController implements Initializable {

    @FXML
    private Button btnBuscarMascota;

    @FXML
    private Button btnRegresar;

    @FXML
    private TableColumn<Consulta, String> colDiagnostico;

    @FXML
    private TableColumn<Consulta, String> colFecha;

    @FXML
    private TableColumn<Consulta, String> colHora;

    @FXML
    private TableColumn<Consulta, String> colMotivo;

    @FXML
    private TableView<Consulta> tablaHistorial;

    @FXML
    private TextField txtBuscarMascota;
    Personal personal;
    MascotaController mascotaController;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        mascotaController = new MascotaController(main.clinica);

        colFecha.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFecha().toString()));
        colHora.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getHora().toString()));
        colMotivo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMotivo()));
        colDiagnostico.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDiagnostico()));
    }

    @FXML
    void clickBuscar(ActionEvent event) {
        if (!txtBuscarMascota.getText().isBlank()) {
            String id = txtBuscarMascota.getText().trim();
            Mascota mascota = mascotaController.buscarMascota(id);

            if (mascota != null) {
                tablaHistorial.setItems(FXCollections.observableArrayList(mascota.getHistorial()));
            } else {
                tablaHistorial.getItems().clear();
                Alert alerta = new Alert(Alert.AlertType.WARNING, "No se encontró la mascota con id: " + id);
                alerta.showAndWait();
            }
        }
    }
    @FXML
    void clickRegresar(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/lobbyPersonal.fxml"));//cambiar ubicacion
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);//cambiar dimensiones
        Stage stage = new Stage();
        stage.setScene(scene);
        LobbyPersonalViewController controller = fxmlLoader.getController();
        controller.setPersonal(personal);

        //cerrar ventana de inicio de sesion
        Stage activo = (Stage) btnRegresar.getScene().getWindow();
        activo.close();

        stage.show();
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }
}
