package co.edu.uniquindio.clinicaraul.model;

import java.time.LocalDate;

public class Cita {
    private LocalDate fecha;
    private String lugar;
    private Mascota mascota;
    private Veterinario veterinario;

    public Cita(LocalDate fecha, String lugar, Mascota mascota, Veterinario veterinario) {
        this.fecha = fecha;
        this.lugar = lugar;
        this.mascota = mascota;
        this.veterinario = veterinario;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public String getFechaString() {
        return fecha.toString();
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

}
