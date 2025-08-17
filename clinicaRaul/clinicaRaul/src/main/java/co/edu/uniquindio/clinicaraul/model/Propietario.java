package co.edu.uniquindio.clinicaraul.model;

public class Propietario extends Persona{
    private String telefono;
    private String direccion;

    public Propietario(String nombre, String id, String telefono, String direccion) {
        super(nombre, id);
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

}
