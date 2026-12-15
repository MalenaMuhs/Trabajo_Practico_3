
package Ej1;

import java.util.ArrayList;
import java.util.Scanner;

public class Obj_lista {
    public static void main(String[] args) {

        ArrayList<Alumno> alumnos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- MENU ALUMNOS ---");
            System.out.println("1. Agregar alumno");
            System.out.println("2. Eliminar alumno");
            System.out.println("3. Buscar alumno");
            System.out.println("4. Mostrar alumnos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese el legajo: ");
                    int legajo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese la nota: ");
                    double nota = sc.nextDouble();

                    Alumno nuevo = new Alumno(legajo, nombre, nota);

                    alumnos.add(nuevo);

                    System.out.println("Alumno agregado.");
                    break;

                case 2:
                    System.out.print("Ingrese el legajo a eliminar: ");
                    int legajoEliminar = sc.nextInt();

                    boolean eliminado = false;

                    for (int i = 0; i < alumnos.size(); i++) {

                        if (alumnos.get(i).getLegajo() == legajoEliminar) {
                            alumnos.remove(i);
                            eliminado = true;
                            break;
                        }
                    }

                    if (eliminado) {
                        System.out.println("Alumno eliminado.");
                    } else {
                        System.out.println("Alumno no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el legajo a buscar: ");
                    int legajoBuscar = sc.nextInt();

                    boolean encontrado = false;

                    for (int i = 0; i < alumnos.size(); i++) {

                        if (alumnos.get(i).getLegajo() == legajoBuscar) {
                            alumnos.get(i).mostrarDatos();
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Alumno no encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("\nLISTADO DE ALUMNOS:");

                    for (int i = 0; i < alumnos.size(); i++) {
                        alumnos.get(i).mostrarDatos();
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
