package co.edu.uniquindio.clinicaraul;

import co.edu.uniquindio.clinicaraul.model.Clinica;
import co.edu.uniquindio.clinicaraul.viewController.FxClinicaViewController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class main extends Application {
    public static Clinica clinica = new Clinica("Clinica de Clinica");

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(main.class.getResource("/co/edu/uniquindio/clinicaraul/fxClinica.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 602, 401);
        this.clinica = Clinica.quemarClinica();
        FxClinicaViewController controller = fxmlLoader.getController();
        controller.getClinica();
        stage.setScene(scene);
        stage.show();
    }
}
