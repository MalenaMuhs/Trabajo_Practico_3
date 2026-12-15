
package Ej6;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Libreria {

    private ArrayList<Libro> libros;
    private ArrayList<Proveedor> proveedores;
    private ArrayList<Encargo> encargos;

    private Scanner teclado;

    public Libreria() {

        libros = new ArrayList<>();
        proveedores = new ArrayList<>();
        encargos = new ArrayList<>();

        teclado = new Scanner(System.in);
    }


    public void registrarNovela() {

        System.out.println("\n--- REGISTRAR NOVELA ---");

        System.out.print("Título: ");
        String titulo = teclado.nextLine();

        ArrayList<String> autores = ingresarAutores();

        System.out.print("Editorial: ");
        String editorial = teclado.nextLine();

        System.out.print("Año: ");
        int anio = leerEntero();

        Formato formato = elegirFormato();

        System.out.print("ISBN: ");
        String isbn = teclado.nextLine();

        if (buscarLibro(isbn) != null) {
            System.out.println("Ya existe un libro con ese ISBN.");
            return;
        }

        System.out.print("Stock: ");
        int stock = leerEntero();

        if (stock < 0) {
            System.out.println("El stock no puede ser negativo.");
            return;
        }

        Subgenero subgenero = elegirSubgenero();

        System.out.print("Cantidad de capítulos: ");
        int capitulos = leerEntero();

        if (capitulos <= 0) {
            System.out.println("La cantidad debe ser mayor a cero.");
            return;
        }

        Novela novela = new Novela(
                titulo, autores, editorial, anio, formato,
                isbn, stock, subgenero, capitulos
        );

        libros.add(novela);

        guardar();

        System.out.println("Novela registrada correctamente.");
    }

    public void registrarLibroTecnico() {

        System.out.println("\n--- REGISTRAR LIBRO TÉCNICO ---");

        System.out.print("Título: ");
        String titulo = teclado.nextLine();

        ArrayList<String> autores = ingresarAutores();

        System.out.print("Editorial: ");
        String editorial = teclado.nextLine();

        System.out.print("Año: ");
        int anio = leerEntero();

        Formato formato = elegirFormato();

        System.out.print("ISBN: ");
        String isbn = teclado.nextLine();

        if (buscarLibro(isbn) != null) {
            System.out.println("Ya existe un libro con ese ISBN.");
            return;
        }

        System.out.print("Stock: ");
        int stock = leerEntero();

        if (stock < 0) {
            System.out.println("El stock no puede ser negativo.");
            return;
        }

        Area area = elegirArea();

        System.out.print("Cantidad de capítulos: ");
        int cantidad = leerEntero();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a cero.");
            return;
        }

        ArrayList<ArrayList<String>> capitulos = new ArrayList<>();

        for (int i = 0; i < cantidad; i++) {

            ArrayList<String> materias = new ArrayList<>();

            System.out.println("\nCapítulo " + (i + 1));

            System.out.print("Cantidad de materias: ");
            int cantidadMaterias = leerEntero();

            for (int j = 0; j < cantidadMaterias; j++) {

                System.out.print("Materia " + (j + 1) + ": ");
                materias.add(teclado.nextLine());
            }

            capitulos.add(materias);
        }

        LibroTecnico libro = new LibroTecnico(
                titulo, autores, editorial, anio, formato,
                isbn, stock, area, capitulos
        );

        libros.add(libro);

        guardar();

        System.out.println("Libro técnico registrado correctamente.");
    }


    public ArrayList<String> ingresarAutores() {

        ArrayList<String> autores = new ArrayList<>();

        System.out.print("Cantidad de autores: ");
        int cantidad = leerEntero();

        if (cantidad <= 0) {
            System.out.println("Debe ingresar al menos un autor.");
            return ingresarAutores();
        }

        for (int i = 0; i < cantidad; i++) {

            System.out.print("Autor " + (i + 1) + ": ");
            autores.add(teclado.nextLine());
        }

        return autores;
    }


    public void registrarProveedor() {

        System.out.println("\n--- REGISTRAR PROVEEDOR ---");

        System.out.print("Nombre del proveedor: ");
        String nombre = teclado.nextLine();

        ArrayList<String> editoriales = new ArrayList<>();

        System.out.print("Cantidad de editoriales que representa: ");
        int cantidad = leerEntero();

        if (cantidad <= 0) {
            System.out.println("Debe ingresar al menos una editorial.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {

            System.out.print("Editorial " + (i + 1) + ": ");
            editoriales.add(teclado.nextLine());
        }

        Proveedor proveedor = new Proveedor(nombre, editoriales);

        proveedores.add(proveedor);

        guardar();

        System.out.println("Proveedor registrado correctamente.");
    }

    public Libro buscarLibro(String isbn) {

        for (Libro libro : libros) {

            if (libro.getISBN().equalsIgnoreCase(isbn)) {
                return libro;
            }
        }

        return null;
    }

    public void consultarLibro() {

        System.out.print("\nIngrese el ISBN: ");
        String isbn = teclado.nextLine();

        Libro libro = buscarLibro(isbn);

        if (libro == null) {
            System.out.println("Libro no encontrado.");
        } else {
            System.out.println(libro);
        }
    }


    public void mostrarLibros() {

        System.out.println("\n--- CATÁLOGO DE LIBROS ---");

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    public void venderLibro() {

        System.out.println("\n--- VENDER LIBRO ---");

        System.out.print("Ingrese ISBN: ");
        String isbn = teclado.nextLine();

        Libro libro = buscarLibro(isbn);

        if (libro == null) {
            System.out.println("El libro no existe.");
            return;
        }

        if (libro.getStock() > 0) {

            libro.setStock(libro.getStock() - 1);

            guardar();

            System.out.println("Venta realizada correctamente.");
            System.out.println("Stock restante: " + libro.getStock());

        } else {

            System.out.println("No hay stock disponible.");

            System.out.print("¿Desea registrar un encargo? (S/N): ");
            String respuesta = teclado.nextLine();

            if (respuesta.equalsIgnoreCase("S")) {
                registrarEncargo(libro);
            }
        }
    }

    public void registrarEncargo(Libro libro) {

        System.out.print("Nombre del cliente: ");
        String cliente = teclado.nextLine();

        Proveedor proveedorEncontrado = null;

        for (Proveedor proveedor : proveedores) {

            if (proveedor.abastece(libro.getEditorial())) {
                proveedorEncontrado = proveedor;
                break;
            }
        }

        if (proveedorEncontrado == null) {
            System.out.println("No hay proveedor para esa editorial.");
            return;
        }

        Encargo encargo = new Encargo(
                cliente, libro, proveedorEncontrado
        );

        encargos.add(encargo);

        guardar();

        System.out.println("Encargo registrado correctamente.");
        System.out.println("Proveedor asignado: "
                + proveedorEncontrado.getNombre());
    }

    public void mostrarProveedores() {

        System.out.println("\n--- PROVEEDORES ---");

        if (proveedores.isEmpty()) {
            System.out.println("No hay proveedores registrados.");
            return;
        }

        for (Proveedor proveedor : proveedores) {
            System.out.println(proveedor);
        }
    }

    public void mostrarEncargos() {

        System.out.println("\n--- ENCARGOS ---");

        if (encargos.isEmpty()) {
            System.out.println("No hay encargos registrados.");
            return;
        }

        for (Encargo encargo : encargos) {
            System.out.println(encargo);
        }
    }

    public Formato elegirFormato() {

        System.out.println("\n1. Tapas duras");
        System.out.println("2. Edición económica");
        System.out.print("Seleccione formato: ");

        int opcion = leerEntero();

        if (opcion == 1) {
            return Formato.TAPAS_DURAS;
        }

        return Formato.EDICION_ECONOMICA;
    }

    public Subgenero elegirSubgenero() {

        Subgenero[] opciones = Subgenero.values();

        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }

        System.out.print("Seleccione subgénero: ");

        int opcion = leerEntero();

        if (opcion < 1 || opcion > opciones.length) {
            System.out.println("Opción incorrecta.");
            return elegirSubgenero();
        }

        return opciones[opcion - 1];
    }

    public Area elegirArea() {

        Area[] opciones = Area.values();

        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }

        System.out.print("Seleccione área: ");

        int opcion = leerEntero();

        if (opcion < 1 || opcion > opciones.length) {
            System.out.println("Opción incorrecta.");
            return elegirArea();
        }

        return opciones[opcion - 1];
    }

    public int leerEntero() {

        while (true) {
            try {
                return Integer.parseInt(teclado.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número válido: ");
            }
        }
    }

    public void guardar() {

        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream("libreria.dat"))) {

            salida.writeObject(libros);
            salida.writeObject(proveedores);
            salida.writeObject(encargos);

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public void cargar() {

        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream("libreria.dat"))) {

            libros = (ArrayList<Libro>) entrada.readObject();
            proveedores = (ArrayList<Proveedor>) entrada.readObject();
            encargos = (ArrayList<Encargo>) entrada.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("No hay datos guardados. Se inicia una librería nueva.");
        }
    }

    public void iniciar() {

        int opcion;

        do {

            System.out.println("\n===== LIBRERÍA =====");
            System.out.println("1. Registrar novela");
            System.out.println("2. Registrar libro técnico");
            System.out.println("3. Registrar proveedor");
            System.out.println("4. Buscar libro");
            System.out.println("5. Mostrar catálogo");
            System.out.println("6. Vender libro");
            System.out.println("7. Mostrar proveedores");
            System.out.println("8. Mostrar encargos");
            System.out.println("0. Salir");

            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    registrarNovela();
                    break;

                case 2:
                    registrarLibroTecnico();
                    break;

                case 3:
                    registrarProveedor();
                    break;

                case 4:
                    consultarLibro();
                    break;

                case 5:
                    mostrarLibros();
                    break;

                case 6:
                    venderLibro();
                    break;

                case 7:
                    mostrarProveedores();
                    break;

                case 8:
                    mostrarEncargos();
                    break;

                case 0:
                    guardar();
                    System.out.println("Saliendo de la librería...");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 0);
    }

    public static void main(String[] args) {

        Libreria libreria = new Libreria();

        libreria.cargar();

        libreria.iniciar();
    }
}