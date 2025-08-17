package co.edu.uniquindio.clinicaraul.viewController;
import co.edu.uniquindio.clinicaraul.controller.CitaController;
import co.edu.uniquindio.clinicaraul.main;
import co.edu.uniquindio.clinicaraul.model.Cita;
import co.edu.uniquindio.clinicaraul.model.Personal;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class BuscarCitasViewController implements Initializable {
    @FXML
    private Button btnBuscarCitas;

    @FXML
    private TableColumn<Cita, String> colHora;

    @FXML
    private TableColumn<Cita, String> colMascota;

    @FXML
    private TableColumn<Cita, String> colPropietario;

    @FXML
    private TableColumn<Cita, String> colVeterinario;

    @FXML
    private DatePicker dateBuscar;
    @FXML
    private Button btnRegresar;

    @FXML
    private TableView<Cita> tablaCitas;
    CitaController citaController;
    Personal personal;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        citaController = new CitaController(main.clinica);

        colHora.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFechaString()));
        colMascota.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMascota().getNombre()));
        colPropietario.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMascota().getPropietario().getNombre()));
        colVeterinario.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getVeterinario().getNombre()));
    }

    @FXML
    void clickBuscar(ActionEvent event) {
        LocalDate fechaSeleccionada = dateBuscar.getValue();

        if (fechaSeleccionada != null) {
            List<Cita> citasFiltradas = citaController.getCitas().stream()
                    .filter(cita -> cita.getFecha().equals(fechaSeleccionada))
                    .collect(Collectors.toList());

            tablaCitas.setItems(FXCollections.observableArrayList(citasFiltradas));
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
