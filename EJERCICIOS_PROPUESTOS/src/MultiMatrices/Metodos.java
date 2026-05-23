
package MultiMatrices;
import java.util.Scanner;

public class Metodos {
    Scanner entrada;
    int[][] A;
    int[][] B;
    int[][] C;
    int filasA;
    int columnasA;
    int filasB;
    int columnasB;
    public Metodos() {
        entrada = new Scanner(System.in);
        System.out.print("Filas matriz A: ");
        filasA = entrada.nextInt();
        System.out.print("Columnas matriz A: ");
        columnasA = entrada.nextInt();
        System.out.print("Filas matriz B: ");
        filasB = entrada.nextInt();
        System.out.print("Columnas matriz B: ");
        columnasB = entrada.nextInt();
        if (columnasA != filasB) {
            System.out.println("No se puede multiplicar");
            System.exit(0);
        }
        A = new int[filasA][columnasA];
        B = new int[filasB][columnasB];
        C = new int[filasA][columnasB];
    }

    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Leer Matrices");
        System.out.println("[2] Multiplicar Matrices");
        System.out.println("[3] Recorrer Matrices");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void leerMatrices() {
        System.out.println("\nMATRIZ A");
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                A[i][j] = entrada.nextInt();
            }
        }
        System.out.println("\nMATRIZ B");
        for (int i = 0; i < B.length; i++) {
            for (int j = 0; j < B[0].length; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                B[i][j] = entrada.nextInt();
            }
        }
    }

    public void multiplicarMatrices() {
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B[0].length; j++) {
                for (int k = 0; k < A[0].length; k++) {
                    C[i][j] = C[i][j] + (A[i][k] * B[k][j]);
                }
            }
        }
        System.out.println("Multiplicacion realizada");
    }

    public void recorrerMatrices() {
        System.out.println("\nMATRIZ RESULTADO");
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[0].length; j++) {
                System.out.print(C[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
