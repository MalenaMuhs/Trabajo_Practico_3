
package Ej6;

import java.io.Serializable;
import java.util.ArrayList;

public abstract class Libro implements Serializable {

    private static final long serialVersionUID = 1L;

    private String titulo;
    private ArrayList<String> autores;
    private String editorial;
    private int anio;
    private Formato formato;
    private String ISBN;
    private int stock;

    public Libro() {
    }
    

    public Libro(String titulo, ArrayList<String> autores,
                 String editorial, int anio, Formato formato,
                 String ISBN, int stock) {

        this.titulo = titulo;
        this.autores = autores;
        this.editorial = editorial;
        this.anio = anio;
        this.formato = formato;
        this.ISBN = ISBN;
        this.stock = stock;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public ArrayList<String> getAutores() {
        return autores;
    }

    public void setAutores(ArrayList<String> autores) {
        this.autores = autores;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public Formato getFormato() {
        return formato;
    }

    public void setFormato(Formato formato) {
        this.formato = formato;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getStock() {
        return stock;
    }

   
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    @Override
    public String toString() {

        return "\nTítulo: " + titulo
                + "\nAutores: " + autores
                + "\nEditorial: " + editorial
                + "\nAño: " + anio
                + "\nFormato: " + formato
                + "\nISBN: " + ISBN
                + "\nStock: " + stock;
    }
}