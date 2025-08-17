package co.edu.uniquindio.clinicaraul.viewController;
import co.edu.uniquindio.clinicaraul.controller.MascotaController;
import co.edu.uniquindio.clinicaraul.controller.PropietarioController;
import co.edu.uniquindio.clinicaraul.controller.VeterinarioController;
import co.edu.uniquindio.clinicaraul.main;
import co.edu.uniquindio.clinicaraul.model.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardViewController implements Initializable {
    @FXML
    private Button btnRegis;

    @FXML
    private Button btnRegisMas;

    @FXML
    private Button btnRegisVet;

    @FXML
    private Button btnmascota;

    @FXML
    private Button btnpropietario;

    @FXML
    private Button btnveterano;

    @FXML
    private ChoiceBox<Especialidad> chcEspeciali;

    @FXML
    private ChoiceBox<Especie> chcEspecie;

    @FXML
    private ChoiceBox<Propietario> chcPropietario;

    @FXML
    private Pane panemascota;

    @FXML
    private Pane panepropietario;

    @FXML
    private Pane paneveterinario;

    @FXML
    private TextField txtDirec;

    @FXML
    private TextField txtEdad;

    @FXML
    private TextField txtIdMas;

    @FXML
    private TextField txtIdPro;

    @FXML
    private TextField txtIdVet;

    @FXML
    private TextField txtNombreMas;

    @FXML
    private TextField txtNombrePro;

    @FXML
    private TextField txtNombreVet;

    @FXML
    private TextField txtRaza;

    @FXML
    private TextField txtTel;

    Personal personal;

    PropietarioController propietarioController;
    MascotaController mascotaController;
    VeterinarioController veterinarioController;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        propietarioController = new PropietarioController(main.clinica);
        mascotaController = new MascotaController(main.clinica);
        veterinarioController = new VeterinarioController(main.clinica);

        chcEspecie.setItems(FXCollections.observableArrayList(Especie.values()));
        chcEspeciali.setItems(FXCollections.observableArrayList(Especialidad.values()));

        chcPropietario.getItems().setAll(propietarioController.getListaPropietarios());


        //Sintaxis para que la choice box muestre el nombre del propietario mas el id y no una direccion x
        chcPropietario.setConverter(new javafx.util.StringConverter<Propietario>() {
            @Override
            public String toString(Propietario p) {
                if (p == null) return "";
                return p.getNombre() + " (" + p.getId() + ")";
            }

            @Override
            public Propietario fromString(String string) {
                return null;
            }
        });


    }

    @FXML
    void clickRegis(ActionEvent event) throws IOException {
        if (!txtNombrePro.getText().isEmpty() && !txtIdPro.getText().isEmpty() && !txtTel.getText().isEmpty() && !txtDirec.getText().isEmpty()) {
            Propietario propietario = new Propietario(
                    txtNombrePro.getText(),
                    txtIdPro.getText(),
                    txtTel.getText(),
                    txtDirec.getText()
            );
            propietarioController.agregarPropietario(propietario);
            JOptionPane.showMessageDialog(null,"Se creo el propietario con exito");

            chcPropietario.getItems().setAll(propietarioController.getListaPropietarios());
            limpiarPropietario();
            regresarLobby();
        }
    }

    @FXML
    void clickRegisMas(ActionEvent event) throws IOException {
        if (!txtNombreMas.getText().isEmpty() && !txtIdMas.getText().isEmpty()
                && chcEspecie.getValue() != null && !txtRaza.getText().isEmpty()
                && !txtEdad.getText().isEmpty() && chcPropietario.getValue() != null) {

            Mascota mascota = new Mascota(
                    txtNombreMas.getText(),
                    txtRaza.getText(),
                    Integer.parseInt(txtEdad.getText()),
                    txtIdMas.getText(),
                    chcPropietario.getValue(),
                    chcEspecie.getValue()
            );
            mascotaController.agregarMascota(mascota);
            JOptionPane.showMessageDialog(null,"Se creo la mascota con exito");
            limpiarMascota();
            regresarLobby();
        }
    }

    @FXML
    void clickRegisVet(ActionEvent event) throws IOException {
        if (!txtNombreVet.getText().isEmpty() && !txtIdVet.getText().isEmpty()
                && chcEspeciali.getValue() != null) {

            Veterinario veterinario = new Veterinario(
                    txtNombreVet.getText(),
                    txtIdVet.getText(),
                    true,
                    chcEspeciali.getValue()
            );
            veterinarioController.agregarVeterinario(veterinario);
            JOptionPane.showMessageDialog(null,"Se creo el veterinario con exito");
            limpiarVeterinario();
            regresarLobby();
        }
    }

    public void regresarLobby() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/lobbyPersonal.fxml"));//cambiar ubicacion
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);//cambiar dimensiones
        Stage stage = new Stage();
        stage.setScene(scene);
        LobbyPersonalViewController controller = fxmlLoader.getController();
        controller.setPersonal(personal);

        //cerrar ventana de inicio de sesion
        Stage activo = (Stage) btnmascota.getScene().getWindow();
        activo.close();

        stage.show();
    }

    @FXML
    void clickmascota(ActionEvent event) {
        panepropietario.setVisible(false);
        panemascota.setVisible(true);
        paneveterinario.setVisible(false);
    }

    @FXML
    void clickpropietario(ActionEvent event) {
        panepropietario.setVisible(true);
        panemascota.setVisible(false);
        paneveterinario.setVisible(false);
    }

    @FXML
    void clickveterano(ActionEvent event) {
        panepropietario.setVisible(false);
        panemascota.setVisible(false);
        paneveterinario.setVisible(true);
    }

    private void limpiarPropietario() {
        txtNombrePro.clear();
        txtIdPro.clear();
        txtTel.clear();
        txtDirec.clear();
    }

    private void limpiarMascota() {
        txtNombreMas.clear();
        txtIdMas.clear();
        txtRaza.clear();
        txtEdad.clear();
        chcEspecie.setValue(null);
        chcPropietario.setValue(null);
    }

    private void limpiarVeterinario() {
        txtNombreVet.clear();
        txtIdVet.clear();
        chcEspeciali.setValue(null);
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }
}
