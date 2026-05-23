package MatrizTranspuestaDS;
import java.util.Random;
import java.util.Scanner;

public class Metodos {
    Scanner entrada;
    Random aleatorio;
    int[][] matriz;
    int n;
    public Metodos() {
        entrada = new Scanner(System.in);
        aleatorio = new Random();
        System.out.print("Ingrese tamaño N de la matriz: ");
        n = entrada.nextInt();
        matriz = new int[n][n];
    }

    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Generar Matriz");
        System.out.println("[2] Transpuesta sobre Diagonal Secundaria");
        System.out.println("[3] Recorrer Matriz");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void generarMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = aleatorio.nextInt(99) + 1;
            }
        }
        System.out.println("Matriz generada");
    }

    public void transpuestaSecundaria() {
        int aux;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length - i - 1; j++) {
                aux = matriz[i][j];
                matriz[i][j] = matriz[matriz.length - 1 - j][matriz.length - 1 - i];
                matriz[matriz.length - 1 - j][matriz.length - 1 - i] = aux;
            }
        }
        System.out.println("Transpuesta realizada");
    }

    public void recorrerMatriz() {
        System.out.println("\nMATRIZ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}