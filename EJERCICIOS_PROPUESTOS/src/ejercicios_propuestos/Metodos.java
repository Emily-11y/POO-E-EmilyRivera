
package ejercicios_propuestos;
import java.util.Scanner;

public class Metodos {
    Scanner entrada;
    int A[];
    int B[];

    public Metodos() {
        entrada = new Scanner(System.in);
        this.A =new int[10];
        this.B =new int[10];
    }

    public int menu() {
        System.out.println("\nMENU PRINCIPAL");
        System.out.println("(1) Leer Arreglo A");
        System.out.println("(2) Calcular Factoriales");
        System.out.println("(3) Imprimir Arreglos");
        System.out.println("(0) Salir");
        return entrada.nextInt();

    }

    public void leerArreglo() {
        System.out.println("Ingrese 10 numeros");
        for (int i = 0; i < A.length; i++) {
            System.out.print("A[" + i + "]: ");
            A[i] = entrada.nextInt();
        }
    }

    public void calcularFactoriales() {
        for (int i = 0; i < A.length; i++) {
            B[i] = factorial(A[i]);
        }
        System.out.println("Factoriales calculados");
    }

    public int factorial(int num) {
        if (num == 0 || num == 1) {
            return 1;
        } else {
            return num * factorial(num - 1);
        }
    }

    public void imprimirArreglos() {
        System.out.println("\nARREGLO A");
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }

        System.out.println("\n\nARREGLO B");
        for (int i = 0; i < B.length; i++) {
            System.out.print(B[i] + " ");
        }
        System.out.println();
    }
}