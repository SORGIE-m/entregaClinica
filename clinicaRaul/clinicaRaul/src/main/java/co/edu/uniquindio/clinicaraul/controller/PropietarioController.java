package co.edu.uniquindio.clinicaraul.controller;

import co.edu.uniquindio.clinicaraul.model.Clinica;
import co.edu.uniquindio.clinicaraul.model.Propietario;

import java.util.List;

public class PropietarioController {
    Clinica clinica;

    public PropietarioController(Clinica clinica) {
        this.clinica = clinica;
    }
    public void agregarPropietario(Propietario propietario) {
        clinica.getListPropietarios().add(propietario);
    }
    public List<Propietario> getListaPropietarios() {
        return clinica.getListPropietarios();
    }
}
