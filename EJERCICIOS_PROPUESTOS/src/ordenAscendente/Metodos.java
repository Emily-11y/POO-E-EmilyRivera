
package ordenAscendente;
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
        System.out.println("[2] Verificar Orden Ascendente");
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

    public void verificarOrden() {
        boolean ordenado = true;
        for (int i = 0; i < ev - 1; i++) {
            if (myArreglo[i] > myArreglo[i + 1]) {
                ordenado = false;
            }
        }
        if (ordenado) {
            System.out.println("El arreglo SI esta ordenado ascendentemente");
        } else {
            System.out.println("El arreglo NO esta ordenado ascendentemente");
        }
    }

    public void recorrerArreglo() {
        System.out.println("\nARREGLO");
        for (int i = 0; i < ev; i++) {
            System.out.print(myArreglo[i] + " ");
        }
        System.out.println();
    }
}
