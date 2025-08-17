package co.edu.uniquindio.clinicaraul.controller;

import co.edu.uniquindio.clinicaraul.model.Clinica;
import co.edu.uniquindio.clinicaraul.model.Mascota;

import java.util.List;

public class MascotaController {
    Clinica clinica;

    public MascotaController(Clinica clinica) {
        this.clinica = clinica;
    }

    public void agregarMascota(Mascota mascota) {
        clinica.getListMascotas().add(mascota);
    }

    public Mascota buscarMascota(String id) {
        return clinica.buscarMascota(id);
    }
    public List<Mascota> getListaMascotas() {
        return clinica.getListMascotas();
    }
}
