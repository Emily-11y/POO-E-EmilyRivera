
package NotasAlumnos;
import java.util.Random;
import java.util.Scanner;

public class Metodos {
    Scanner entrada;
    Random aleatorio;
    double[][] notas;
    public Metodos() {
        entrada = new Scanner(System.in);
        aleatorio = new Random();
        notas = new double[20][4];
    }
    
    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Generar Notas");
        System.out.println("[2] Media de cada Alumno");
        System.out.println("[3] Media de cada Asignatura");
        System.out.println("[4] Media de toda la Clase");
        System.out.println("[5] Recorrer Matriz");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void generarNotas() {
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[0].length; j++) {
                notas[i][j] = aleatorio.nextInt(11);
            }
        }
    }

    public void mediaAlumno() {
        double suma;
        double media;
        for (int i = 0; i < notas.length; i++) {
            suma = 0;
            for (int j = 0; j < notas[0].length; j++) {
                suma += notas[i][j];
            }
            media = suma / notas[0].length;
            System.out.println("Alumno " + (i + 1) + ": " + media);
        }
    }

    public void mediaAsignatura() {
        double suma;
        double media;
        for (int j = 0; j < notas[0].length; j++) {
            suma = 0;
            for (int i = 0; i < notas.length; i++) {
                suma += notas[i][j];
            }
            media = suma / notas.length;
            System.out.println("Asignatura " + (j + 1) + ": " + media);
        }
    }

    public void mediaClase() {
        double suma = 0;
        double media;
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[0].length; j++) {
                suma += notas[i][j];
            }
        }
        media = suma / (notas.length * notas[0].length);
        System.out.println("Media de toda la clase: " + media);
    }

    public void recorrerMatriz() {
        System.out.println("\nNOTAS DE LOS ESTUDIANTES");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Alumno " + (i + 1) + ": ");
            for (int j = 0; j < notas[0].length; j++) {
                System.out.print(notas[i][j] + " ");
            }
            System.out.println();
        }
    }
}
