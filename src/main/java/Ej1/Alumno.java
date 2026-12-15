
package Ej1;

public class Alumno {
   private int legajo;
    private String nombre;
    private double nota;

    public Alumno() {
    }
    
    public Alumno(int legajo, String nombre, double nota) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.nota = nota;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
    
    public int getLegajo() {
        return legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public void mostrarDatos() {
        System.out.println("Legajo: " + legajo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);
        System.out.println("------------------");
    } 

    @Override
    public String toString() {
        return "Alumno{" + "legajo=" + legajo + ", nombre=" + nombre + ", nota=" + nota + '}';
    }
    
}
