package co.edu.uniquindio.clinicaraul.model;

public class Tratamiento {
    private String duracion;
    private String medicamento;
    private String dosis;

    public Tratamiento(String duracion, String medicamento, String dosis) {
        this.duracion = duracion;
        this.medicamento = medicamento;
        this.dosis = dosis;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public String getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(String medicamento) {
        this.medicamento = medicamento;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }
}
