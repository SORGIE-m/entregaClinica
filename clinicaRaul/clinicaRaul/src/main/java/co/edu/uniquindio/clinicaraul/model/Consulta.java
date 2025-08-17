package co.edu.uniquindio.clinicaraul.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedList;

public class Consulta {
    private LocalDate fecha;
    private LocalTime hora;
    private String motivo;
    private String diagnostico;
    private LinkedList<Tratamiento> listTratamiento = new LinkedList<>();

    public Consulta(LocalDate fecha, LocalTime hora, String motivo, String diagnostico) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public LinkedList<Tratamiento> getListTratamiento() {
        return listTratamiento;
    }

    public void setListTratamiento(LinkedList<Tratamiento> listTratamiento) {
        this.listTratamiento = listTratamiento;
    }
}
