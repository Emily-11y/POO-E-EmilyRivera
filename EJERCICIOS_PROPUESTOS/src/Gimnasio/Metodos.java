
package Gimnasio;
import java.util.Scanner;

public class Metodos {
    Scanner entrada;
    String[] clientes;
    int[][] asistencia;
    String[] descuento;
    String[] dias = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab"};
    int ev;
    public Metodos() {
        entrada = new Scanner(System.in);
        clientes = new String[10];
        asistencia = new int[10][6];
        descuento = new String[10];
        ev = 0;

    }

    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Leer Clientes");
        System.out.println("[2] Registrar Asistencia");
        System.out.println("[3] Recorrer Matriz");
        System.out.println("[4] Clientes con Descuento");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void leerClientes() {
        System.out.println("Ingrese cantidad de clientes:");
        ev = entrada.nextInt();
        entrada.nextLine();

        for (int i = 0; i < ev; i++) {
            System.out.print("Cliente " + (i + 1) + ": ");
            clientes[i] = entrada.nextLine();
        }
    }

    public void registrarAsistencia() {
        for (int i = 0; i < ev; i++) {
            System.out.println("\nCliente: " + clientes[i]);
            for (int j = 0; j < dias.length; j++) {
                System.out.print("Asistio el " + dias[j] + " ? (1=SI / 0=NO): ");
                asistencia[i][j] = entrada.nextInt();
            }
        }
    }

    public void recorrerMatriz() {
        System.out.println("\nCONTROL DE ASISTENCIA");
        System.out.print("Cliente\t");
        for (int j = 0; j < dias.length; j++) {
            System.out.print(dias[j] + "\t");
        }
        System.out.println();

        for (int i = 0; i < ev; i++) {
            System.out.print(clientes[i] + "\t");
            for (int j = 0; j < dias.length; j++) {
                System.out.print(asistencia[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public void clientesDescuento() {
        int cont;
        int k = 0;
        System.out.println("\nCLIENTES CON 20% DE DESCUENTO");
        for (int i = 0; i < ev; i++) {
            cont = 0;
            for (int j = 0; j < dias.length; j++) {
                if (asistencia[i][j] == 1) {
                    cont++;
                }
            }
            if (cont >= 3) {
                descuento[k] = clientes[i];
                System.out.println(descuento[k]);
                k++;
            }
        }
    }
}
