
package NotasAlumno;
import java.util.Scanner;

public class Metodos {
    Scanner entrada;
    double[][] notas;
    int alumnos;
    int cursos;

    public Metodos() {
        entrada = new Scanner(System.in);
        System.out.print("Ingrese numero de alumnos: ");
        alumnos = entrada.nextInt();
        System.out.print("Ingrese numero de cursos: ");
        cursos = entrada.nextInt();
        notas = new double[alumnos][cursos];
    }

    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Cargar Notas");
        System.out.println("[2] Recorrer Matriz");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void cargarNotas() {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("\nAlumno " + (i + 1));
            for (int j = 0; j < notas[0].length; j++) {
                System.out.print("Ingrese nota del curso " + (j + 1) + ": ");
                notas[i][j] = entrada.nextDouble();
            }
        }
        System.out.println("Notas cargadas correctamente");
    }

    public void recorrerMatriz() {
        System.out.println("\nNOTAS DE LOS ALUMNOS");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Alumno " + (i + 1) + ": ");
            for (int j = 0; j < notas[0].length; j++) {
                System.out.print(notas[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
