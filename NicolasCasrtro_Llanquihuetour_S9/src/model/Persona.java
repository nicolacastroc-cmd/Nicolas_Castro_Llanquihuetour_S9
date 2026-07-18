package model;


import registros.Registrable;

public abstract class Persona implements Registrable{
    private Rut rut;
    private String nombre;
    private String correo;
    private Direccion ubicacion;

    public Persona (Rut rut, String nombre, String correo, Direccion ubicacion) {
        this.rut = rut;
        this.nombre = nombre;
        this.correo = correo;
        this.ubicacion = ubicacion;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Direccion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Direccion ubicacion) {
        this.ubicacion = ubicacion;
    }
    @Override
    public String toString() {
        return "RUT: " + rut + " | Nombre: " + nombre + " | Correo: " + correo + " | Ubicación: " + ubicacion;
    }
}
