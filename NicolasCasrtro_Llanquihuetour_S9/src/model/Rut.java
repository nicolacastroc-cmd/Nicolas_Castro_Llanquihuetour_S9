package model;

import exceptions.RutInvalidoException;


public class Rut {
    // Encapsulamiento: Atributo privado
    private String valor;

    // Constructor con validación explícita
    public Rut(String rutRaw) throws RutInvalidoException {
        if (rutRaw == null || !rutRaw.contains("-")) {
            throw new RutInvalidoException("El formato del RUT requiere un guion verificador (-).");
        }
        this.valor = rutRaw.trim();
    }

    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }


    @Override
    public String toString() {
        return valor;
    }
}
