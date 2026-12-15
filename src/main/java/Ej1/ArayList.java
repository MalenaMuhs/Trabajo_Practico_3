package Ej1;
import java.util.ArrayList;
import java.util.Scanner;

public class ArayList {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- MENU LISTA DE ENTEROS ---");
            System.out.println("1. Agregar numero");
            System.out.println("2. Eliminar numero");
            System.out.println("3. Buscar numero");
            System.out.println("4. Mostrar lista");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese un numero: ");
                    int nuevo = sc.nextInt();

                    numeros.add(nuevo);
                    System.out.println("Numero agregado.");
                    break;

                case 2:
                    System.out.print("Ingrese el numero a eliminar: ");
                    int eliminar = sc.nextInt();

                    if (numeros.remove(Integer.valueOf(eliminar))) {
                        System.out.println("Numero eliminado.");
                    } else {
                        System.out.println("El numero no existe.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el numero a buscar: ");
                    int buscar = sc.nextInt();

                    if (numeros.contains(buscar)) {
                        System.out.println("El numero existe en la lista.");
                    } else {
                        System.out.println("El numero no existe.");
                    }
                    break;

                case 4:
                    System.out.println("Elementos de la lista:");

                    for (int i = 0; i < numeros.size(); i++) {
                        System.out.println(numeros.get(i));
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
