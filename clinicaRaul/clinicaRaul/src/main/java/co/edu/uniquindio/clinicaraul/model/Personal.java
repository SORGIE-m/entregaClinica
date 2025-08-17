package co.edu.uniquindio.clinicaraul.model;

import java.util.LinkedList;

public class Personal extends Persona{
    private String cuentaBancaria;
    private LinkedList<Cita> listaCitas = new LinkedList<>();

    public Personal (String nombre, String id, String cuentaBancaria) {
        super(nombre, id);
        this.cuentaBancaria = cuentaBancaria;
    }

    public String getCuentaBancaria() {
        return cuentaBancaria;
    }

    public void setCuentaBancaria(String cuentaBancaria) {
        this.cuentaBancaria = cuentaBancaria;
    }

    public LinkedList<Cita> getListaCitas() {
        return listaCitas;
    }

    public void setListaCitas(LinkedList<Cita> listaCitas) {
        this.listaCitas = listaCitas;
    }
}
