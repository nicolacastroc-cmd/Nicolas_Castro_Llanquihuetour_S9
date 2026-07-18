package app;

import model.*;
import registros.Registrable;
import utils.LectorArchivos;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static List<Registrable> registrosSistema = new ArrayList<>();
    private static Map<String, Producto> inventarioProductos;
    private static List<OrdenDeCompra> ordenesEmitidas = new ArrayList<>();
    private static int contadorOrdenes = 1001;

    public static void main(String[] args) {
        System.out.println("=== Iniciando Sistema Llanquihue Tour ===");

        String rutaPersonas = "personas.txt";
        String rutaProductos = "productos.txt";

        // Rutas relativas adaptables al entorno local
        if (!new File(rutaPersonas).exists()) rutaPersonas = "src/data/personas.txt";
        if (!new File(rutaProductos).exists()) rutaProductos = "src/data/productos.txt";

        // Carga y población automatizada de colecciones
        registrosSistema.addAll(LectorArchivos.cargarPersonas(rutaPersonas));
        inventarioProductos = LectorArchivos.cargarProductos(rutaProductos);

        System.out.println("¡Base de datos cargada con éxito!\n");
        menuPrincipal();
    }

    private static void menuPrincipal() {
        Scanner scanner = new Scanner(System.in);
        int op = 0;
        do {
            System.out.println("   LLANQUIHUE TOUR - CONTROL DE GESTIÓN   ");
            System.out.println("1. Recorrer y Mostrar Colecciones ");//(Polimorfismo)
            System.out.println("2. Buscar y Filtrar por RUT ");//(Uso de instanceof)
            System.out.println("3. Generar Nueva Reserva ");//(Trazabilidad)"
            System.out.println("4. Historial Operacional de Ventas");
            System.out.println("5. Salir");
            System.out.print("Elija una opción: ");
            try {
                op = Integer.parseInt(scanner.nextLine());
                switch (op) {
                    case 1 -> listarEntidades();
                    case 2 -> buscarPorRut(scanner);
                    case 3 -> crearOrden(scanner);
                    case 4 -> mostrarOrdenes();
                    case 5 -> System.out.println("Saliendo del prototipo de ingeniería.");
                    default -> System.out.println("Opción incorrecta.");
                }
            } catch (Exception e) {
                System.out.println("Error: Ingrese una opción numérica válida.");
            }
        } while (op != 5);
    }

    private static void listarEntidades() {
        System.out.println("\n--- REGISTROS TOTALES (MÉTODOS DE INTERFAZ) ---");

        for (Registrable r : registrosSistema) {
            r.mostrarDatos(); // Invocación polimórfica en tiempo de ejecución
        }
    }

    private static void buscarPorRut(Scanner sc) {
        System.out.print("\nIngrese RUT a consultar (sin puntos con guion): ");
        String buscado = sc.nextLine().trim();
        boolean encontrado = false;

        for (Registrable r : registrosSistema) {

            if (r instanceof Persona p) {
                if (p.getRut().toString().equalsIgnoreCase(buscado)) {
                    System.out.println("\n[Registro Encontrado] Detalles Completos de la Entidad:");
                    System.out.println(p); // Llama al toString() sobreescrito de la subclase
                    encontrado = true;
                    break;
                }
            }
        }
        if (!encontrado) System.out.println("El RUT especificado no pertenece a la base de datos.");
    }

    private static void crearOrden(Scanner sc) {
        System.out.println("\n--- APERTURA DE NUEVA RESERVA ---");
        System.out.print("Ingrese RUT del Cliente que compra: ");
        String rutStr = sc.nextLine().trim();

        Persona clienteActual = null;
        for (Registrable r : registrosSistema) {

            if (r instanceof Cliente c && c.getRut().toString().equalsIgnoreCase(rutStr)) {
                clienteActual = c;
                break;
            }
        }

        if (clienteActual == null) {
            System.out.println("Error: Operación cancelada. Solo los Clientes registrados pueden realizar compras.");
            return;
        }

        System.out.print("Ingrese Número de Tarjeta (16 dígitos): ");
        String nroT = sc.nextLine().trim();
        System.out.print("Tipo (Débito/Crédito): ");
        String tipoT = sc.nextLine().trim();
        Tarjeta tarjeta = new Tarjeta(nroT, tipoT);

        // Instanciación de composición de negocio
        OrdenDeCompra nuevaOrden = new OrdenDeCompra(contadorOrdenes++, clienteActual, tarjeta);

        System.out.println("\nExperiencias Turísticas Disponibles:");
        inventarioProductos.forEach((k, v) -> System.out.println("Código: " + k + " | " + v.getDescripcion() + " ($" + v.getPrecio() + ")"));

        String codigoProd;
        do {
            System.out.print("\nIngrese el código del producto para asociar (o escriba 'FIN' para consolidar): ");
            codigoProd = sc.nextLine().toUpperCase().trim();

            if (inventarioProductos.containsKey(codigoProd)) {
                nuevaOrden.agregarProducto(inventarioProductos.get(codigoProd));
                System.out.println("¡Tour añadido con éxito al carro!");
            } else if (!codigoProd.equals("FIN")) {
                System.out.println("Código erróneo. Intente nuevamente.");
            }
        } while (!codigoProd.equals("FIN"));


        ordenesEmitidas.add(nuevaOrden);
        System.out.println("\n¡Transacción cerrada exitosamente!");
        System.out.println(nuevaOrden);
    }

    private static void mostrarOrdenes() {
        System.out.println("\n--- HISTORIAL DE AUDITORÍA OPERACIONAL ---");
        if (ordenesEmitidas.isEmpty()) {
            System.out.println("No existen registros operacionales en esta sesión.");
            return;
        }
        for (OrdenDeCompra o : ordenesEmitidas) {
            System.out.println(o);
        }
    }
}

