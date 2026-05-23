
package SumParImpar;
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
        System.out.println("[1] Leer Arreglo");
        System.out.println("[2] Sumar Pares e Impares");
        System.out.println("[3] Recorrer Arreglo");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void leerArreglo() {
        for (int i = 0; i < myArreglo.length; i++) {
            System.out.print("Ingrese elemento [" + i + "]: ");
            myArreglo[i] = entrada.nextInt();
        }
        ev = myArreglo.length;
    }

    public void sumarParesImpares() {
        int sumaPares = 0;
        int sumaImpares = 0;
        for (int i = 0; i < ev; i++) {
            if (myArreglo[i] % 2 == 0) {
                sumaPares += myArreglo[i];
            } else {
                sumaImpares +=myArreglo[i];
            }
        }
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Suma de impares: " + sumaImpares);
    }

    public void recorrerArreglo() {
        System.out.println("\nARREGLO");
        for (int i = 0; i < ev; i++) {
            System.out.print(myArreglo[i] + " ");
        }
        System.out.println();
    }
}
