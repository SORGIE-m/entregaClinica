package co.edu.uniquindio.clinicaraul.controller;

import co.edu.uniquindio.clinicaraul.model.Clinica;
import co.edu.uniquindio.clinicaraul.model.Personal;

public class PersonalController {

    Clinica clinica;

    public PersonalController(Clinica clinica) {
        this.clinica = clinica;
    }

    public boolean buscarPersonal(String nombre, String id) {
        return clinica.buscarPersonal(nombre, id);
    }

    public Personal traerPersonal(String nombre, String id) {
        return clinica.traerPersonal(nombre, id);
    }
}
