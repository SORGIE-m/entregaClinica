package co.edu.uniquindio.clinicaraul.model;

import java.util.LinkedList;

public class Veterinario extends Persona{
    private boolean disponible;
    private Especialidad especialidad;
    private LinkedList<Consulta> listConsultas  = new LinkedList<>();

    public Veterinario(String nombre, String id, boolean disponible, Especialidad especialidad) {
        super(nombre, id);
        this.disponible = disponible;
        this.especialidad = especialidad;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public LinkedList<Consulta> getListConsultas() {
        return listConsultas;
    }

    public void setListConsultas(LinkedList<Consulta> listConsultas) {
        this.listConsultas = listConsultas;
    }
}
