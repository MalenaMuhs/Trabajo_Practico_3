
package Ej4;
import java.io.Serializable;
public class Contacto implements Serializable {
    private static final long serialVersionUID = 1L; //versión de la clase es compatible con la que se utilizó al guardar el objeto.
    
    private String nombre;
    private String apellido;
    private String telefonoLinea;
    private String telefonoMovil;
    private String telefonoTrabajo;
    private String email;
    private String origen;

    public Contacto() {
    }

    public Contacto(String nombre, String apellido, String telefonoLinea, String telefonoMovil, String telefonoTrabajo, String email, String origen) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefonoLinea = telefonoLinea;
        this.telefonoMovil = telefonoMovil;
        this.telefonoTrabajo = telefonoTrabajo;
        this.email = email;
        this.origen = origen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefonoLinea() {
        return telefonoLinea;
    }

    public void setTelefonoLinea(String telefonoLinea) {
        this.telefonoLinea = telefonoLinea;
    }

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public void setTelefonoMovil(String telefonoMovil) {
        this.telefonoMovil = telefonoMovil;
    }

    public String getTelefonoTrabajo() {
        return telefonoTrabajo;
    }

    public void setTelefonoTrabajo(String telefonoTrabajo) {
        this.telefonoTrabajo = telefonoTrabajo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }
    
    

    @Override
    public String toString() {
        return "Contacto{" + "nombre=" + nombre + ", apellido=" + apellido + ", telefonoLinea=" + telefonoLinea + ", telefonoMovil=" + telefonoMovil + ", telefonoTrabajo=" + telefonoTrabajo + ", email=" + email + ", origen=" + origen + '}';
    }
    
    
    
}
