
package ventaautomóviles;
//En una empresa dedicada a la venta de Automoviles existe el siguiente


import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejecutor {

    public static void main(String[] args) {

        Scanner tcl = new Scanner(System.in);

        String nombre;
        int edad;
        int numAutos;
        double salarioMinimo;

        String continuar;

        try {

            FileWriter archivo = new FileWriter("vendedores.txt", true);
            PrintWriter escribir = new PrintWriter(archivo);

            do {

                System.out.println("\nINGRESO DE DATOS");

                System.out.print("Nombre: ");
                nombre = tcl.nextLine();

                System.out.print("Edad: ");
                edad = tcl.nextInt();

                System.out.print("Salario mínimo: ");
                salarioMinimo = tcl.nextDouble();

                System.out.print("Número de autos vendidos: ");
                numAutos = tcl.nextInt();

                tcl.nextLine();

                // Crear objeto
                Vendedor v1 = new Vendedor(nombre, edad, salarioMinimo, numAutos);

                // Mostrar datos
                v1.mostrarDatos();

                // Guardar en archivo
                escribir.println(v1.guardarArchivo());

                System.out.print("\n¿Desea ingresar otro vendedor? (si/no): ");
                continuar = tcl.nextLine();

            } while (continuar.equalsIgnoreCase("si"));

            escribir.close();
            archivo.close();

            System.out.println("\nDatos guardados correctamente.");

        } catch (IOException e) {

            System.out.println("Error al guardar archivo");

        }

    }
}
  

