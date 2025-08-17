package co.edu.uniquindio.clinicaraul.viewController;

import co.edu.uniquindio.clinicaraul.controller.CitaController;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import javax.swing.*;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class AgendarCitaViewController implements Initializable {

    @FXML
    private Button btnAgendar;

    @FXML
    private ComboBox<Mascota> cbMascota;

    @FXML
    private ComboBox<Propietario> cbPropietario;

    @FXML
    private ComboBox<Veterinario> cbVeterinario;

    @FXML
    private DatePicker dateCita;

    @FXML
    private TextField txtHora;
    CitaController citaController;
    PropietarioController propietarioController;
    MascotaController mascotaController;
    VeterinarioController veterinarioController;
    Personal personal;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        citaController = new CitaController(main.clinica);
        propietarioController = new PropietarioController(main.clinica);
        mascotaController = new MascotaController(main.clinica);
        veterinarioController = new VeterinarioController(main.clinica);

        // Llenar combos con datos
        cbPropietario.setItems(FXCollections.observableArrayList(propietarioController.getListaPropietarios()));
        cbVeterinario.setItems(FXCollections.observableArrayList(veterinarioController.getListaVeterinarios()));
        cbMascota.setItems(FXCollections.observableArrayList(mascotaController.getListaMascotas()));

        cbPropietario.setConverter(new StringConverter<Propietario>() {

            @Override
            public String toString(Propietario p) {
                return (p != null) ? p.getNombre() + " (" + p.getId() + ")" : "";
            }
            @Override
            public Propietario fromString(String string) { return null; }
        });

        cbMascota.setConverter(new StringConverter<Mascota>() {
            @Override
            public String toString(Mascota m) {
                return (m != null) ? m.getNombre() + " (" + m.getEspecie() + ")" : "";
            }
            @Override
            public Mascota fromString(String string) { return null; }
        });

        cbVeterinario.setConverter(new StringConverter<Veterinario>() {
            @Override
            public String toString(Veterinario v) {
                return (v != null) ? v.getNombre() + " - " + v.getEspecialidad() : "";
            }
            @Override
            public Veterinario fromString(String string) { return null; }
        });

    }

    @FXML
    void clickAgendar(ActionEvent event) throws IOException {
        Propietario propietario = cbPropietario.getValue();
        Mascota mascota = cbMascota.getValue();
        Veterinario veterinario = cbVeterinario.getValue();
        LocalDate fecha = dateCita.getValue();
        String hora = txtHora.getText();

        if (propietario != null && mascota != null && veterinario != null && fecha != null && !hora.isBlank()) {
            Cita cita = new Cita(fecha, hora, mascota, veterinario);
            citaController.agregarCita(cita);
            JOptionPane.showMessageDialog(null, "Se creo la cita correctamente");
            regresarLobby();
        }else {
            JOptionPane.showMessageDialog(null, "Digite los campos correctamente");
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
        Stage activo = (Stage) btnAgendar.getScene().getWindow();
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
