
package Ej6;
import java.io.Serializable;
import java.util.ArrayList;

public class Proveedor implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private ArrayList<String> editoriales;

    public Proveedor(String nombre, ArrayList<String> editoriales) {
        this.nombre = nombre;
        this.editoriales = editoriales;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<String> getEditoriales() {
        return editoriales;
    }

    public boolean abastece(String editorial) {

        for (String e : editoriales) {

            if (e.equalsIgnoreCase(editorial)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "Proveedor: " + nombre
                + " | Editoriales: " + editoriales;
    }
}