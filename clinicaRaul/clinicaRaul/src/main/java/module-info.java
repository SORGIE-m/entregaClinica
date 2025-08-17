module co.edu.uniquindio.clinicaraul {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens co.edu.uniquindio.clinicaraul to javafx.fxml;
    opens co.edu.uniquindio.clinicaraul.viewController to javafx.fxml;
    exports co.edu.uniquindio.clinicaraul;
}