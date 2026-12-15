
package Ej5;

import java.io.Serializable;

public class DetalleReserva implements Serializable {

    private static final long serialVersionUID = 1L;

    private Auto auto;
    private double precio;
    private boolean entregado;

    public DetalleReserva(Auto auto, double precio) {
        this.auto = auto;
        this.precio = precio;
        this.entregado = false;
    }

    public Auto getAuto() {
        return auto;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isEntregado() {
        return entregado;
    }

    public void setEntregado(boolean entregado) {
        this.entregado = entregado;
    }

    @Override
    public String toString() {
        return auto.getMarca() + " " + auto.getModelo()
                + " | Matrícula: " + auto.getMatricula()
                + " | Precio: $" + precio
                + " | Entregado: " + (entregado ? "Sí" : "No");
    }
}