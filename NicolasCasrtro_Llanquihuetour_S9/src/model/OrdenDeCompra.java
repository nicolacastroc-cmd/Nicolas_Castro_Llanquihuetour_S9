package model;

import java.util.ArrayList;
import java.util.List;

public class OrdenDeCompra {
    private int idOrden;
    private Persona cliente;
    private List<Producto> items; // Colección interna de objetos Producto (Composición)
    private Tarjeta tarjetaPago;

    public OrdenDeCompra(int idOrden, Persona cliente, Tarjeta tarjetaPago) {
        this.idOrden = idOrden;
        this.cliente = cliente;
        this.tarjetaPago = tarjetaPago;
        this.items = new ArrayList<>(); // Inicialización de la estructura dinámica
    }


    public void agregarProducto(Producto p) {
        this.items.add(p);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : items) {
            total += p.getPrecio();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ORDEN DE COMPRA N°: ").append(idOrden).append("\n");
        sb.append("Cliente: ").append(cliente.getNombre()).append(" (RUT: ").append(cliente.getRut()).append(")\n");
        sb.append("Medio de Pago: ").append(tarjetaPago).append("\n");
        sb.append("Detalle de Items:\n");
        if (items.isEmpty()) {
            sb.append("  [Sin productos asignados]\n");
        } else {
            // Recorrido interno de la lista
            for (Producto p : items) {
                // CORREGIDO: Se agregaron los paréntesis () a getDescripcion
                sb.append("  - ").append(p.getDescripcion()).append(" ($").append(p.getPrecio()).append(")\n");
            }
        }
        sb.append("TOTAL: $").append(calcularTotal()).append("\n");
        return sb.toString();
    }
}
