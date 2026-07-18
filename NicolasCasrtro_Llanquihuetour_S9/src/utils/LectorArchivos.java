package utils;

import exceptions.RutInvalidoException;
import model.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LectorArchivos {

    public static List<Persona> cargarPersonas(String ruta) {
        List<Persona> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(";");
                if (d.length == 7) {
                    try {
                        Rut rutValido = new Rut(d[0]);
                        Direccion dir = new Direccion(d[3], d[4]);

                        if (d[5].equalsIgnoreCase("Cliente")) {
                            lista.add(new Cliente(rutValido, d[1], d[2], dir, d[6]));
                        } else if (d[5].equalsIgnoreCase("Empleado")) {
                            lista.add(new Empleado(rutValido, d[1], d[2], dir, d[6]));
                        }
                    } catch (RutInvalidoException e) {
                        System.err.println("[EXCEPCIÓN PERSONALIZADA] Registro saltado: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al acceder al archivo de personas: " + e.getMessage());
        }
        return lista;
    }

    public static Map<String, Producto> cargarProductos(String ruta) {
        Map<String, Producto> mapa = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(";");
                if (d.length == 3) {
                    Producto p = new Producto(d[0], d[1], Double.parseDouble(d[2]));
                    mapa.put(p.getCodigo(), p);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al acceder al archivo de productos: " + e.getMessage());
        }
        return mapa;
    }
}
