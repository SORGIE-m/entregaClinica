package co.edu.uniquindio.clinicaraul.viewController;
import co.edu.uniquindio.clinicaraul.main;
import co.edu.uniquindio.clinicaraul.model.Personal;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class LobbyPersonalViewController {

    @FXML
    private Button btnAgenConsul;

    @FXML
    private Button btnBuscarCit;

    @FXML
    private Button btnHistoriConsul;

    @FXML
    private Button btnRegistrarElem;
    Personal personal;

    @FXML
    void clickAgenConsul(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/agendarCita.fxml"));//cambiar ubicacion
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = new Stage();
        stage.setScene(scene);
        AgendarCitaViewController controller = fxmlLoader.getController();
        controller.setPersonal(personal);

        //cerrar ventana de inicio de sesion
        Stage activo = (Stage) btnAgenConsul.getScene().getWindow();
        activo.close();

        stage.show();
    }

    @FXML
    void clickBuscarCit(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/buscarCitas.fxml"));//cambiar ubicacion
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = new Stage();
        stage.setScene(scene);
        BuscarCitasViewController controller = fxmlLoader.getController();
        controller.setPersonal(personal);

        //cerrar ventana de inicio de sesion
        Stage activo = (Stage) btnAgenConsul.getScene().getWindow();
        activo.close();

        stage.show();
    }

    @FXML
    void clickHistoriConsul(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/historialConsultas.fxml"));//cambiar ubicacion
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = new Stage();
        stage.setScene(scene);
        HistorialConsultasViewController controller = fxmlLoader.getController();
        controller.setPersonal(personal);

        //cerrar ventana de inicio de sesion
        Stage activo = (Stage) btnAgenConsul.getScene().getWindow();
        activo.close();

        stage.show();
    }

    @FXML
    void clickRegistrarElem(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/dashboard.fxml"));//cambiar ubicacion
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = new Stage();
        stage.setScene(scene);
        DashboardViewController controller = fxmlLoader.getController();
        controller.setPersonal(personal);

        //cerrar ventana de inicio de sesion
        Stage activo = (Stage) btnAgenConsul.getScene().getWindow();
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
