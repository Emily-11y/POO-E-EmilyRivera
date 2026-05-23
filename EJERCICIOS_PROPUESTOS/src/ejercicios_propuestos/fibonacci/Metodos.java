package ejercicios_propuestos.fibonacci;
import java.util.Scanner;

public class Metodos {
    Scanner entrada;
    int[] myArreglo;
    int ev;
    public Metodos() {
        entrada = new Scanner(System.in);
        myArreglo = new int[10];
        ev = 0;
    }

    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Generar Serie Fibonacci");
        System.out.println("[2] Recorrer Arreglo");
        System.out.println("[0] Salir");
        return entrada.nextInt();

    }

    public void generarSerie() {
        for (int i = 0; i < myArreglo.length; i++) {
            myArreglo[i] = fibonacci(i);
        }
        ev = myArreglo.length;
        System.out.println("Serie Fibonacci generada");

    }
    public int fibonacci(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public void recorrerArreglo() {
        System.out.println("\nSERIE FIBONACCI");
        for (int i = 0; i < ev; i++) {
            System.out.print(myArreglo[i] + " ");
        }
        System.out.println();
    }
}
