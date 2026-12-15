
package Ej5;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class Reserva implements Serializable {

    private static final long serialVersionUID = 1L;

    private Cliente cliente;
    private ArrayList<DetalleReserva> detalles;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double precioTotal;

    public Reserva(Cliente cliente, LocalDate fechaInicio,
                   LocalDate fechaFin) {
        this.cliente = cliente;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.detalles = new ArrayList<>();
        this.precioTotal = 0;
    }

    public void agregarAuto(Auto auto, double precio) {
        DetalleReserva detalle = new DetalleReserva(auto, precio);

        detalles.add(detalle);
        precioTotal += precio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<DetalleReserva> getDetalles() {
        return detalles;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public boolean marcarEntregado(String matricula) {

        for (DetalleReserva detalle : detalles) {

            if (detalle.getAuto().getMatricula().equalsIgnoreCase(matricula)) {

                detalle.setEntregado(true);
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {

        String texto = "\nCLIENTE: "
                + cliente.getNombre() + " " + cliente.getApellido()
                + "\nFecha de inicio: " + fechaInicio
                + "\nFecha de fin: " + fechaFin
                + "\nAUTOS RESERVADOS:\n";

        for (DetalleReserva detalle : detalles) {
            texto += detalle.toString() + "\n";
        }

        texto += "PRECIO TOTAL: $" + precioTotal;

        return texto;
    }
}