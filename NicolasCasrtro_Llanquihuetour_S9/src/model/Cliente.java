package model;

public class Cliente extends Persona {
    private String categoria;

    public Cliente(Rut rut, String nombre, String correo, Direccion ubicacion, String categoria) {
        super(rut, nombre, correo, ubicacion);
        this.categoria = categoria;
    }

    public String getCategoria() { return categoria; }

    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public void registrar() {
        System.out.println("[REGISTRO] Guardando en cartera de clientes: " + getNombre());
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Cliente - " + categoria + "] " + getNombre() + " (RUT: " + getRut() + ")");
    }

    @Override
    public String toString() {
        return super.toString() + " | Categoría Comercial: " + categoria;
    }
}
