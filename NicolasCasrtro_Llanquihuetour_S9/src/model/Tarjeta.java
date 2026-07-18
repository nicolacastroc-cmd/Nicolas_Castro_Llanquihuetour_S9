package model;

public class Tarjeta {
    private String numero;
    private String tipo;

    public Tarjeta(String numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        String ultimosDigitos = (numero.length() >= 4) ? numero.substring(numero.length() - 4) : numero;
        return tipo + " (Terminada en **** " + ultimosDigitos + ")";
    }
}
