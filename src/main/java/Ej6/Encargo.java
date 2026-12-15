
package Ej6;

import java.io.Serializable;

public class Encargo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String cliente;
    private Libro libro;
    private Proveedor proveedor;

    public Encargo() {
    }

    public Encargo(String cliente, Libro libro, Proveedor proveedor) {
        this.cliente = cliente;
        this.libro = libro;
        this.proveedor = proveedor;
    }

    @Override
    public String toString() {

        return "\n--- ENCARGO ---"
                + "\nCliente: " + cliente
                + "\nLibro: " + libro.getTitulo()
                + "\nISBN: " + libro.getISBN()
                + "\nProveedor: " + proveedor.getNombre();
    }
}