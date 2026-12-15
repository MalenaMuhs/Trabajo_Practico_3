
package Ej3;
import java.util.Scanner;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Buscar {
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la ruta del archivo: ");
        String rutaArchivo = sc.nextLine();

        System.out.print("Ingrese el texto que desea buscar: ");
        String textoBuscado = sc.nextLine();

        File archivo = new File(rutaArchivo);

        if (archivo.exists() && archivo.isFile()) { //verica si existe

            boolean encontrado = false;

            try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) { //por si tirar error

                String linea;

                while ((linea = lector.readLine()) != null && !encontrado ) {
                    if (linea.toLowerCase().contains(textoBuscado.toLowerCase())) {//le pongo por si usurio pone en mayuscula o todo en minuscula 
                        encontrado = true;
                    }
                }

                if (encontrado) {
                    System.out.println("El texto se encuentra en el archivo.");
                } else {
                    System.out.println("El texto no se encuentra en el archivo.");
                }

            } catch (IOException e) {
                System.out.println("Error al leer el archivo: " + e.getMessage());
            }

        } else {
            System.out.println("El archivo no existe o la ruta no es valida.");
        }

        sc.close();
    }
}
