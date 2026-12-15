
package Ej6;

import java.util.ArrayList;

public class LibroTecnico extends Libro {

    private static final long serialVersionUID = 1L;

    private Area area;
    private ArrayList<ArrayList<String>> capitulos;

    public LibroTecnico(String titulo, ArrayList<String> autores,
                        String editorial, int anio, Formato formato,
                        String ISBN, int stock, Area area,
                        ArrayList<ArrayList<String>> capitulos) {

        super(titulo, autores, editorial, anio, formato, ISBN, stock);

        this.area = area;
        this.capitulos = capitulos;
    }

    public Area getArea() {
        return area;
    }

    public ArrayList<ArrayList<String>> getCapitulos() {
        return capitulos;
    }

    @Override
    public String toString() {

        return "\n--- LIBRO TÉCNICO ---"
                + super.toString()
                + "\nÁrea: " + area
                + "\nMaterias por capítulo: " + capitulos;
    }
}