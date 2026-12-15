
package Ej2;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.InputMismatchException;

public class iterator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();
        int opcion = 0;

        do {

            try {

                System.out.println("\n--- MENU ---");
                System.out.println("1. Agregar nombre");
                System.out.println("2. Eliminar nombre");
                System.out.println("3. Mostrar nombres");
                System.out.println("4. Buscar nombre");
                System.out.println("5. Salir");
                System.out.print("Ingrese una opcion: ");

                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1:

                        System.out.print("Ingrese un nombre: ");
                        String nombre = sc.nextLine();

                        nombres.add(nombre);

                        System.out.println("Nombre agregado.");

                        break;

                    case 2:

                        System.out.print("Ingrese el nombre a eliminar: ");
                        String eliminar = sc.nextLine();

                        Iterator<String> itEliminar = nombres.iterator();

                        boolean eliminado = false;

                        while (itEliminar.hasNext()) {

                            String actual = itEliminar.next();

                            if (actual.equalsIgnoreCase(eliminar)) {

                                itEliminar.remove();
                                eliminado = true;
                            }
                        }

                        if (eliminado) {
                            System.out.println("Nombre eliminado.");
                        } else {
                            System.out.println("El nombre no existe.");
                        }

                        break;

                    case 3:

                        System.out.println("\nLista de nombres:");

                        Iterator<String> itMostrar = nombres.iterator();

                        while (itMostrar.hasNext()) {

                            System.out.println(itMostrar.next());

                        }

                        break;

                    case 4:

                        System.out.print("Ingrese el nombre a buscar: ");
                        String buscar = sc.nextLine();

                        Iterator<String> itBuscar = nombres.iterator();

                        boolean encontrado = false;

                        while (itBuscar.hasNext()) {

                            String actual = itBuscar.next();

                            if (actual.equalsIgnoreCase(buscar)) {

                                encontrado = true;
                                break;
                            }
                        }

                        if (encontrado) {
                            System.out.println("El nombre se encuentra en la lista.");
                        } else {
                            System.out.println("El nombre no se encuentra.");
                        }

                        break;

                    case 5:

                        System.out.println("Programa finalizado.");

                        break;

                    default:

                        System.out.println("Opcion incorrecta.");
                }

            } catch (InputMismatchException e) {

                System.out.println("Error: debe ingresar un numero.");
                sc.nextLine(); 

            }

        } while (opcion != 5);

        sc.close();
    }
}
