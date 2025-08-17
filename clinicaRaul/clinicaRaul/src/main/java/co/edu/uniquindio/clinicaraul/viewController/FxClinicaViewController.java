package co.edu.uniquindio.clinicaraul.viewController;

import co.edu.uniquindio.clinicaraul.controller.PersonalController;
import co.edu.uniquindio.clinicaraul.main;
import co.edu.uniquindio.clinicaraul.model.Clinica;
import co.edu.uniquindio.clinicaraul.model.Personal;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class FxClinicaViewController {

    @FXML
    private Button btninicioses;

    @FXML
    private PasswordField txtContra;

    @FXML
    private TextField txtUsuario;

    PersonalController personalController;
    Personal personal;

    @FXML
    void clickIniciar(ActionEvent event) throws IOException {
        if (txtUsuario.getText() != null && txtContra.getText() != null) {
            if (personalController.buscarPersonal(txtUsuario.getText(), txtContra.getText())){
                this.personal = personalController.traerPersonal(txtUsuario.getText(), txtContra.getText());
                abrirDashboard(); // abrir nueva ventana
            }else{
                JOptionPane.showMessageDialog(null,"No se encontro ningun personal con esas credenciales");
            }
        }
    }

    public void abrirDashboard() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/lobbyPersonal.fxml"));//cambiar ubicacion
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);//cambiar dimensiones
        Stage stage = new Stage();
        stage.setScene(scene);
        LobbyPersonalViewController controller = fxmlLoader.getController();
        controller.setPersonal(personal);

        //cerrar ventana de inicio de sesion
        Stage activo = (Stage) btninicioses.getScene().getWindow();
        activo.close();

        stage.show();
    }

    public void getClinica() {
        personalController = new PersonalController(main.clinica);
    }

}
