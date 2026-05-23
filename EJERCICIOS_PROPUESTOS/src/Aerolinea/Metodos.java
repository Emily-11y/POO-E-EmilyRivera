
package Aerolinea;
import java.util.Scanner;
public class Metodos {
    Scanner entrada;
    int[][] asientos;
    public Metodos() {
        entrada = new Scanner(System.in);
        asientos = new int[5][4];
    }

    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Ver Estado de Asientos");
        System.out.println("[2] Ocupar Asiento");
        System.out.println("[3] Liberar Asiento");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }
    
    public void verAsientos() {
        System.out.println("\nESTADO DE ASIENTOS");
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[0].length; j++) {
                if (asientos[i][j] == 0) {
                    System.out.print("[V] ");
                } else {
                    System.out.print("[O] ");
                }
            }
            System.out.println();
        }
    }

    public void ocuparAsiento() {
        int fila;
        int columna;
        System.out.print("Ingrese fila contando desde 0: ");
        fila = entrada.nextInt();
        System.out.print("Ingrese asiento Numero?: ");
        columna = entrada.nextInt();
        if (asientos[fila][columna] == 0) {
            asientos[fila][columna] = 1;
            System.out.println("Asiento ocupado correctamente");
        } else {
            System.out.println("El asiento ya esta ocupado");
        }
    }
    
    public void liberarAsiento() {
        int fila;
        int columna;
        System.out.print("Ingrese fila: ");
        fila = entrada.nextInt();
        System.out.print("Ingrese asiento: ");
        columna = entrada.nextInt();
        if (asientos[fila][columna] == 1) {
            asientos[fila][columna] = 0;
            System.out.println("Asiento liberado");
        } else {
            System.out.println("El asiento ya estaba vacio");
        }
    }
}
