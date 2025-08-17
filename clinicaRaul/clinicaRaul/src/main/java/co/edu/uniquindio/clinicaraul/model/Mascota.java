package co.edu.uniquindio.clinicaraul.model;

import java.util.LinkedList;

public class Mascota {
    private String nombre;
    private String raza;
    private int edad;
    private String idMascota;
    private Propietario propietario;
    private Especie especie;
    private LinkedList<Consulta> historial = new LinkedList<>();

    public Mascota(String nombre, String raza, int edad, String idMascota, Propietario propietario, Especie especie) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.idMascota = idMascota;
        this.propietario = propietario;
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(String idMascota) {
        this.idMascota = idMascota;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public LinkedList<Consulta> getHistorial() {
        return historial;
    }

    public void setHistorial(LinkedList<Consulta> historial) {
        this.historial = historial;
    }

    public boolean agregarConsultaHis (Consulta newConsulta){
        historial.add(newConsulta);
        return true;
    }
}
