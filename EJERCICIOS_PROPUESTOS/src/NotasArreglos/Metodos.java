
package NotasArreglos;
import java.util.Scanner;
public class Metodos {
    Scanner entrada;
    String[] alumnos;
    String[] cursos;
    int[][] notas;
    int nAlumnos;
    int nCursos;

    public Metodos() {
        entrada = new Scanner(System.in);
        System.out.print("Ingrese numero de alumnos: ");
        nAlumnos = entrada.nextInt();
        System.out.print("Ingrese numero de cursos: ");
        nCursos = entrada.nextInt();
        alumnos = new String[nAlumnos];
        cursos = new String[nCursos];
        notas = new int[nAlumnos][nCursos];
    }

    public int menu() {
        System.out.println("\n---------- MENU PRINCIPAL ----------");
        System.out.println("[1] Leer Alumnos");
        System.out.println("[2] Leer Cursos");
        System.out.println("[3] Cargar Notas");
        System.out.println("[4] Consultar Nota");
        System.out.println("[5] Recorrer Matriz");
        System.out.println("[0] Salir");
        return entrada.nextInt();
    }

    public void leerAlumnos() {
        entrada.nextLine();
        for (int i = 0; i < alumnos.length; i++) {
            System.out.print("Ingrese nombre del alumno [" + i + "]: ");
            alumnos[i] = entrada.nextLine();
        }
    }

    public void leerCursos() {
        entrada.nextLine();
        for (int i = 0; i < cursos.length; i++) {
            System.out.print("Ingrese curso [" + i + "]: ");
            cursos[i] = entrada.nextLine();
        }
    }

    public void cargarNotas() {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("\nAlumno: " + alumnos[i]);
            for (int j = 0; j < notas[0].length; j++) {
                System.out.print("Nota en " + cursos[j] + ": ");
                notas[i][j] = entrada.nextInt();
            }
        }
        System.out.println("Notas cargadas");
    }

    public void consultarNota() {
        int posAlumno;
        int posCurso;
        System.out.print("Ingrese posicion del alumno: ");
        posAlumno = entrada.nextInt();
        System.out.print("Ingrese posicion del curso: ");
        posCurso = entrada.nextInt();
        System.out.println(
                alumnos[posAlumno]
                + " tiene "
                + notas[posAlumno][posCurso]
                + " en "
                + cursos[posCurso]
        );
    }

    public void recorrerMatriz() {
        System.out.println("\nNOTAS");
        for (int i = 0; i < notas.length; i++) {
            System.out.print(alumnos[i] + "\t");
            for (int j = 0; j < notas[0].length; j++) {
                System.out.print(notas[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

