package co.edu.uniquindio.clinicaraul.controller;

import co.edu.uniquindio.clinicaraul.model.Clinica;
import co.edu.uniquindio.clinicaraul.model.Veterinario;

import java.util.List;

public class VeterinarioController {
    Clinica clinica;

    public VeterinarioController(Clinica clinica) {
        this.clinica = clinica;
    }
    public void agregarVeterinario(Veterinario veterinario){
        clinica.getListVeterinarios().add(veterinario);
    }
    public List<Veterinario> getListaVeterinarios(){
        return clinica.getListVeterinarios();
    }
}
