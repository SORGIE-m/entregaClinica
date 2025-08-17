package co.edu.uniquindio.clinicaraul.controller;

import co.edu.uniquindio.clinicaraul.model.Cita;
import co.edu.uniquindio.clinicaraul.model.Clinica;

import java.util.List;

public class CitaController {
    Clinica clinica;

    public CitaController(Clinica clinica) {
        this.clinica = clinica;
    }

    public void agregarCita(Cita cita) {
        clinica.getListCitas().add(cita);
    }

    public List<Cita> getCitas() {
        return clinica.getListCitas();
    }
}
