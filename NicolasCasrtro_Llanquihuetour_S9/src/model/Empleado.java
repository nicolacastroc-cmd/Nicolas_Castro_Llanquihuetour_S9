package model;

public class Empleado extends Persona {
    private String cargo;

    public Empleado(Rut rut, String nombre, String correo, Direccion ubicacion, String cargo) {
        super(rut, nombre, correo, ubicacion);
        this.cargo = cargo;
    }

    @Override
    public void registrar() {
        System.out.println("[REGISTRO] Vinculando al sistema interno: " + getNombre());
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Empleado - " + cargo + "] " + getNombre() + " (RUT: " + getRut() + ")");
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo: " + cargo;
    }
}
