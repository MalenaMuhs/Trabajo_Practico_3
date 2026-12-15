package Ej4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;

public class main {

    public static void guardar(ArrayList<Contacto> agenda) {

        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream("agenda.dat"))) {//GUARDA OBJETOS Y CREA/ABRE ARCHIVO
            salida.writeObject(agenda);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static ArrayList<Contacto> cargar() {
        ArrayList<Contacto> agenda = new ArrayList<>();

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream("agenda.dat"))) {
            agenda = (ArrayList<Contacto>) entrada.readObject();

        } catch (FileNotFoundException e) {
            System.out.println("Se creara una agenda nueva.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }

        return agenda;
    }
    
    public static void main(String[] args) {
        ArrayList<Contacto> agenda= new ArrayList<>();
        Scanner sc = new Scanner (System.in);
        int opcion = 0;

        do {

            try {

                System.out.println("\n--- AGENDA ---");
                System.out.println("1. Registrar contacto");
                System.out.println("2. Eliminar contacto");
                System.out.println("3. Buscar contacto");
                System.out.println("4. Mostrar todos");
                System.out.println("5. Salir");
                System.out.print("Ingrese una opcion: ");
                
                switch (opcion){
                    case 1: 
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Apellido: ");
                        String apellido = sc.nextLine();

                        System.out.print("Telefono de linea: ");
                        String linea = sc.nextLine();

                        System.out.print("Telefono movil: ");
                        String movil = sc.nextLine();

                        System.out.print("Telefono del trabajo: ");
                        String trabajo = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Origen: ");
                        String origen = sc.nextLine();
                        
                        Contacto nuevo = new Contacto(nombre, apellido, linea, movil,trabajo, email, origen );
                        agenda.add(nuevo);
                        guardar(agenda);
                        System.out.println("Contacto registrado.");

                        break;
                        
                    case 2:  
                        System.out.print("Ingrese el email del contacto a eliminar: ");
                        String emailEliminar = sc.nextLine();
                        
                        Iterator<Contacto> itEliminar = agenda.iterator();
                        boolean eliminado = false;
                        
                        while (itEliminar.hasNext() && !eliminado) {
                            Contacto actual = itEliminar.next();

                            if (actual.getEmail().equalsIgnoreCase(emailEliminar)) {
                                itEliminar.remove();
                                eliminado = true;   
                            }
                        }
                        if (eliminado) {
                            guardar(agenda);
                            System.out.println("Contacto eliminado.");

                        } else {
                            System.out.println("Contacto no encontrado.");
                        }
                        
                        case 3:

                        System.out.print("Ingrese nombre, apellido o email: ");
                        String busqueda = sc.nextLine();

                        boolean encontrado = false;

                        for (Contacto contacto : agenda) {

                            if (contacto.getNombre().equalsIgnoreCase(busqueda)
                                    || contacto.getApellido().equalsIgnoreCase(busqueda)
                                    || contacto.getEmail().equalsIgnoreCase(busqueda)) {

                                System.out.println("\n" + contacto);
                                encontrado = true;
                            }
                        }

                        if (!encontrado) {

                            System.out.println("Contacto no encontrado.");

                        }

                        break;

                    case 4:

                        if (agenda.isEmpty()) {

                            System.out.println("La agenda esta vacia.");

                        } else {

                            for (Contacto contacto : agenda) {

                                System.out.println("\n" + contacto);
                                System.out.println("--------------------");

                            }
                        }

                        break;

                    case 5:

                        guardar(agenda);

                        System.out.println("Agenda guardada. Programa finalizado.");

                        break;

                    default:

                        System.out.println("Opcion incorrecta.");

                }
                        
               } catch (NumberFormatException e) {

                System.out.println("Debe ingresar un numero.");

            }

        } while (opcion != 5);

        sc.close();
    }
}
