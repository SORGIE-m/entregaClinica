package co.edu.uniquindio.clinicaraul.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedList;

public class Clinica {
    private String nombre;
    private LinkedList<Mascota> listMascotas = new LinkedList<>();
    private LinkedList<Persona> listPersonas = new LinkedList<>();
    private LinkedList<Propietario> listPropietarios = new LinkedList<>();
    private LinkedList<Veterinario> listVeterinarios = new LinkedList<>();
    private LinkedList<Cita> listCitas = new LinkedList<>();
    private LinkedList<Consulta> listConsultas  = new LinkedList<>();
    private LinkedList<Personal> listPersonal = new LinkedList<>();

    public Clinica(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LinkedList<Mascota> getListMascotas() {
        return listMascotas;
    }

    public void setListMascotas(LinkedList<Mascota> listMascotas) {
        this.listMascotas = listMascotas;
    }

    public LinkedList<Persona> getListPersonas() {
        return listPersonas;
    }

    public void setListPersonas(LinkedList<Persona> listPersonas) {
        this.listPersonas = listPersonas;
    }

    public LinkedList<Propietario> getListPropietarios() {
        return listPropietarios;
    }

    public void setListPropietarios(LinkedList<Propietario> listPropietarios) {
        this.listPropietarios = listPropietarios;
    }

    public LinkedList<Veterinario> getListVeterinarios() {
        return listVeterinarios;
    }

    public void setListVeterinarios(LinkedList<Veterinario> listVeterinarios) {
        this.listVeterinarios = listVeterinarios;
    }

    public LinkedList<Cita> getListCitas() {
        return listCitas;
    }

    public void setListCitas(LinkedList<Cita> listCitas) {
        this.listCitas = listCitas;
    }

    public LinkedList<Consulta> getListConsultas() {
        return listConsultas;
    }

    public void setListConsultas(LinkedList<Consulta> listConsultas) {
        this.listConsultas = listConsultas;
    }

    public LinkedList<Personal> getListPersonal() {
        return listPersonal;
    }

    public void setListPersonal(LinkedList<Personal> listPersonal) {
        this.listPersonal = listPersonal;
    }

    public boolean agregarMascota (String idMascotaBuscar){
        for (Mascota mascota : listMascotas) {
            if(mascota.getIdMascota().equals(idMascotaBuscar)){
                return false;
            } else {listMascotas.add(mascota);}
        }
        return true;
    }

    public boolean agregarPersona (String idPersonaBuscar){
        for (Persona persona : listPersonas) {
            if(persona.getId().equals(idPersonaBuscar)){
                return false;
            } else {listPersonas.add(persona);}
        }
        return true;
    }

    public boolean agregarPropietario (String idPropietarioBuscar){
        for (Propietario propietario : listPropietarios) {
            if(propietario.getId().equals(idPropietarioBuscar)){
                return false;
            } else {listPropietarios.add(propietario);}
        }
        return true;
    }

    public boolean agregarVeterinario (String idVeterinarioBuscar){
        for (Veterinario veterinario : listVeterinarios) {
            if(veterinario.getId().equals(idVeterinarioBuscar)){
                return false;
            } else {listVeterinarios.add(veterinario);}
        }
        return true;
    }

    public boolean agregarConsulta (Consulta newConsulta){
        listConsultas.add(newConsulta);
        return true;
    }
    public static Clinica quemarClinica(){
        Clinica clinica;
        Mascota mascota1;
        Mascota mascota2;
        Persona persona1;
        Persona persona2;
        Propietario propietario1;
        Propietario propietario2;
        Veterinario veterinario1;
        Veterinario veterinario2;
        Cita cita1;
        Cita cita2;
        Consulta consulta1;
        Consulta consulta2;
        Personal personal1;
        Personal personal2;

        // Configuración inicial de la clínica
        clinica = new Clinica("Veterinaria Patitas");

        // Creación de propietarios
        propietario1 = new Propietario("Carlos Perez", "1001", "555-1234", "Calle 123");
        propietario2 = new Propietario("María Gómez", "1002", "555-5678", "Calle 456");

        // Creación de mascotas
        mascota1 = new Mascota("Firulais", "Labrador", 5, "M001", propietario1, Especie.PERRO);
        mascota2 = new Mascota("Michi", "Siamés", 3, "M002", propietario2, Especie.GATO);

        // Creación de personas
        persona1 = new Persona("Juan Rodriguez", "2001");
        persona2 = new Persona("Ana Torres", "2002");

        // Creación de veterinarios
        veterinario1 = new Veterinario("Dr. Raul", "V001", true, Especialidad.PEQUENIOS);
        veterinario2 = new Veterinario("Dra. Sofia", "V002", false, Especialidad.EXOTICOS);

        // Creación de citas
        cita1 = new Cita(LocalDate.of(2023, 10, 15), "Consultorio 1", mascota1, veterinario1);
        cita2 = new Cita(LocalDate.of(2023, 10, 16), "Consultorio 2", mascota2, veterinario2);

        // Creación de consultas
        consulta1 = new Consulta(LocalDate.of(2023, 10, 15), LocalTime.of(10, 0),
                "Chequeo anual", "Todo normal");
        consulta2 = new Consulta(LocalDate.of(2023, 10, 16), LocalTime.of(11, 30),
                "Vacunación", "Vacuna aplicada");

        // Creación de personal
        personal1 = new Personal("Luis Sanchez", "P001", "123456789");
        personal2 = new Personal("Laura Diaz", "P002", "987654321");
        Personal personal3 = new Personal("pepito", "1234", "00000000");

        // Agregar datos iniciales a la clínica
        mascota1.getHistorial().add(consulta1);
        mascota2.getHistorial().add(consulta2);

        clinica.getListMascotas().add(mascota1);
        clinica.getListMascotas().add(mascota2);

        clinica.getListPropietarios().add(propietario1);

        clinica.getListPersonas().add(persona1);
        clinica.getListPersonas().add(persona2);

        clinica.getListVeterinarios().add(veterinario1);
        clinica.getListVeterinarios().add(veterinario2);

        clinica.getListCitas().add(cita1);
        clinica.getListCitas().add(cita2);

        clinica.getListConsultas().add(consulta1);
        clinica.getListConsultas().add(consulta2);

        clinica.getListPersonal().add(personal1);
        clinica.getListPersonal().add(personal2);
        clinica.getListPersonal().add(personal3);




        return clinica;
    }

    public boolean buscarPersonal (String usuario, String id){
        for(Personal personal : listPersonal){
            if(personal.getId().equals(id) && personal.getNombre().equals(usuario)){
                return true;
            }
        }
        return false;
    }
    public Personal traerPersonal (String usuario, String id){
        for(Personal personal : listPersonal){
            if(personal.getId().equals(id) && personal.getNombre().equals(usuario)){
                return personal;
            }
        }
        return null;
    }
    public Mascota buscarMascota (String id){
        for(Mascota mascota : listMascotas){
            if (mascota.getIdMascota().equals(id)){
                return mascota;
            }
        }
        return null;
    }
}
