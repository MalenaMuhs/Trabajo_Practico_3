
package Ej5;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaAlquiler implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Cliente> clientes;
    private ArrayList<Auto> autos;
    private ArrayList<Reserva> reservas;

    private static final Scanner teclado = new Scanner(System.in);

    public SistemaAlquiler() {
        clientes = new ArrayList<>();
        autos = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    // MENÚ PRINCIPAL

    public void iniciar() {

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE ALQUILER DE AUTOS =====");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Registrar auto");
            System.out.println("3. Crear reserva");
            System.out.println("4. Mostrar clientes");
            System.out.println("5. Mostrar autos");
            System.out.println("6. Mostrar reservas");
            System.out.println("7. Registrar entrega de auto");
            System.out.println("0. Salir");
            System.out.print("Ingrese una opción: ");

            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    registrarCliente();
                    break;

                case 2:
                    registrarAuto();
                    break;

                case 3:
                    crearReserva();
                    break;

                case 4:
                    mostrarClientes();
                    break;

                case 5:
                    mostrarAutos();
                    break;

                case 6:
                    mostrarReservas();
                    break;

                case 7:
                    registrarEntrega();
                    break;

                case 0:
                    guardar();
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 0);
    }



    public void registrarCliente() {

        System.out.println("\n--- REGISTRAR CLIENTE ---");

        System.out.print("Código único: ");
        int codigo = leerEntero();

        if (buscarCliente(codigo) != null) {
            System.out.println("Ese código ya existe.");
            return;
        }

        System.out.print("DNI: ");
        String dni = teclado.nextLine();

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Apellido: ");
        String apellido = teclado.nextLine();

        System.out.print("Dirección: ");
        String direccion = teclado.nextLine();

        System.out.print("Teléfono: ");
        String telefono = teclado.nextLine();

        Cliente cliente = new Cliente(
                codigo, dni, nombre, apellido, direccion, telefono
        );

        clientes.add(cliente);

        guardar();

        System.out.println("Cliente registrado correctamente.");
    }



    public void registrarAuto() {

        System.out.println("\n--- REGISTRAR AUTO ---");

        System.out.print("Matrícula: ");
        String matricula = teclado.nextLine();

        if (buscarAuto(matricula) != null) {
            System.out.println("Ya existe un auto con esa matrícula.");
            return;
        }

        System.out.print("Marca: ");
        String marca = teclado.nextLine();

        System.out.print("Modelo: ");
        String modelo = teclado.nextLine();

        System.out.print("Color: ");
        String color = teclado.nextLine();

        System.out.print("Cantidad de plazas: ");
        int plazas = leerEntero();

        Auto auto = new Auto(matricula, marca, modelo, color, plazas);

        autos.add(auto);

        guardar();

        System.out.println("Auto registrado correctamente.");
    }



    public void crearReserva() {

        System.out.println("\n--- CREAR RESERVA ---");

        if (clientes.isEmpty() || autos.isEmpty()) {
            System.out.println("Primero debe registrar clientes y autos.");
            return;
        }

        mostrarClientes();

        System.out.print("\nIngrese el código del cliente: ");
        int codigo = leerEntero();

        Cliente cliente = buscarCliente(codigo);

        if (cliente == null) {
            System.out.println("No existe ese cliente.");
            return;
        }

        System.out.print("Fecha de inicio (AAAA-MM-DD): ");
        LocalDate fechaInicio = leerFecha();

        System.out.print("Fecha de fin (AAAA-MM-DD): ");
        LocalDate fechaFin = leerFecha();

        if (fechaFin.isBefore(fechaInicio)) {
            System.out.println("La fecha de fin no puede ser anterior al inicio.");
            return;
        }

        Reserva reserva = new Reserva(cliente, fechaInicio, fechaFin);

        mostrarAutos();

        System.out.print("\n¿Cuántos autos desea reservar?: ");
        int cantidad = leerEntero();

        if (cantidad <= 0 || cantidad > autos.size()) {
            System.out.println("Cantidad de autos incorrecta.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {

            System.out.print("\nIngrese la matrícula del auto "
                    + (i + 1) + ": ");

            String matricula = teclado.nextLine();

            Auto auto = buscarAuto(matricula);

            if (auto == null) {
                System.out.println("No existe ese auto. Intente nuevamente.");
                i--;
                continue;
            }

            boolean repetido = false;

            for (DetalleReserva detalle : reserva.getDetalles()) {
                if (detalle.getAuto().getMatricula()
                        .equalsIgnoreCase(matricula)) {
                    repetido = true;
                    break;
                }
            }

            if (repetido) {
                System.out.println("Ese auto ya fue agregado a la reserva.");
                i--;
                continue;
            }

            System.out.print("Precio de alquiler de este auto: $");
            double precio = leerDouble();

            if (precio < 0) {
                System.out.println("El precio no puede ser negativo.");
                i--;
                continue;
            }

            reserva.agregarAuto(auto, precio);
        }

        reservas.add(reserva);

        guardar();

        System.out.println("\nReserva creada correctamente.");
        System.out.println("Precio total: $" + reserva.getPrecioTotal());
    }



    public Cliente buscarCliente(int codigo) {

        for (Cliente cliente : clientes) {

            if (cliente.getCodigo() == codigo) {
                return cliente;
            }
        }

        return null;
    }

    // BUSCAR AUTO POR MATRÍCULA

    public Auto buscarAuto(String matricula) {

        for (Auto auto : autos) {

            if (auto.getMatricula().equalsIgnoreCase(matricula)) {
                return auto;
            }
        }

        return null;
    }



    public void mostrarClientes() {

        System.out.println("\n--- LISTA DE CLIENTES ---");

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }
    }



    public void mostrarAutos() {

        System.out.println("\n--- LISTA DE AUTOS ---");

        if (autos.isEmpty()) {
            System.out.println("No hay autos registrados.");
            return;
        }

        for (Auto auto : autos) {
            System.out.println(auto);
        }
    }



    public void mostrarReservas() {

        System.out.println("\n--- LISTA DE RESERVAS ---");

        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        for (int i = 0; i < reservas.size(); i++) {

            System.out.println("\nReserva número: " + (i + 1));
            System.out.println(reservas.get(i));
        }
    }



    public void registrarEntrega() {

        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        mostrarReservas();

        System.out.print("\nIngrese el número de reserva: ");
        int numero = leerEntero();

        if (numero < 1 || numero > reservas.size()) {
            System.out.println("Número de reserva incorrecto.");
            return;
        }

        Reserva reserva = reservas.get(numero - 1);

        System.out.print("Ingrese la matrícula del auto entregado: ");
        String matricula = teclado.nextLine();

        if (reserva.marcarEntregado(matricula)) {
            guardar();
            System.out.println("Entrega registrada correctamente.");
        } else {
            System.out.println("Ese auto no pertenece a la reserva.");
        }
    }

 

    public void guardar() {

        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream("alquiler.dat"))) {

            salida.writeObject(this);

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }



    public static SistemaAlquiler cargar() {

        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream("alquiler.dat"))) {

            return (SistemaAlquiler) entrada.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No se encontró información guardada. Se inicia un sistema nuevo.");
            return new SistemaAlquiler();
        }
    }



    public static int leerEntero() {

        while (true) {
            try {
                return Integer.parseInt(teclado.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número entero válido: ");
            }
        }
    }



    public static double leerDouble() {

        while (true) {
            try {
                return Double.parseDouble(teclado.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un precio válido: ");
            }
        }
    }


    public static LocalDate leerFecha() {

        while (true) {
            try {
                return LocalDate.parse(teclado.nextLine());
            } catch (DateTimeParseException e) {
                System.out.print("Fecha incorrecta. Use AAAA-MM-DD: ");
            }
        }
    }



    public static void main(String[] args) {

        SistemaAlquiler sistema = SistemaAlquiler.cargar();

        sistema.iniciar();
    }
}