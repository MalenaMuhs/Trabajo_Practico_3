
package Ej6;

import java.util.ArrayList;

public class Novela extends Libro {

    private static final long serialVersionUID = 1L;

    private Subgenero subgenero;
    private int capitulos;

    public Novela(String titulo, ArrayList<String> autores,
                  String editorial, int anio, Formato formato,
                  String ISBN, int stock, Subgenero subgenero,
                  int capitulos) {

        super(titulo, autores, editorial, anio, formato, ISBN, stock);

        this.subgenero = subgenero;
        this.capitulos = capitulos;
    }

    public Subgenero getSubgenero() {
        return subgenero;
    }

    public int getCapitulos() {
        return capitulos;
    }

    @Override
    public String toString() {

        return "\n--- NOVELA ---"
                + super.toString()
                + "\nSubgénero: " + subgenero
                + "\nCapítulos: " + capitulos;
    }
}