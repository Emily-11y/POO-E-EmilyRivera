
package numprimos;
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
        System.out.println("[1] Generar Numeros Primos");
        System.out.println("[2] Recorrer Arreglo");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void generarPrimos() {
        int num = 2;
        int i = 0;
        while (i < myArreglo.length) {
            if (esPrimo(num)) {
                myArreglo[i] = num;
                i++;
            }
            num++;
        }
        ev = myArreglo.length;
        System.out.println("Numeros primos generados");
    }

    public boolean esPrimo(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public void recorrerArreglo() {
        System.out.println("\nNUMEROS PRIMOS");
        for (int i = 0; i < ev; i++) {
            System.out.print(myArreglo[i] + " ");
        }
        System.out.println();
    }
}
