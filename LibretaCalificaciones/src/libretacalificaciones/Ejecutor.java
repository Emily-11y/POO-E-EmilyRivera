
package libretacalificaciones;

import java.util.Scanner;

public class Ejecutor {

    public static void main(String[] args) {

        Scanner tcl = new Scanner(System.in);

        System.out.print("Ingrese cantidad de estudiantes: ");
        int ne = tcl.nextInt();

        tcl.nextLine();

        // arreglo de estudiantes
        LibretaCalificaciones[] estudiantes =
                new LibretaCalificaciones[ne];

        // ciclo estudiantes
        for (int i = 0; i < estudiantes.length; i++) {

            System.out.println("\n========== ESTUDIANTE "
                    + (i + 1) + " ==========");

            System.out.print("Ingrese nombre estudiante: ");
            String nombre = tcl.nextLine();

            System.out.print("Ingrese cantidad de materias: ");
            int nm = tcl.nextInt();

            tcl.nextLine();

            // arreglo materias
            Calificacion[] calificaciones =
                    new Calificacion[nm];

            // ciclo materias
            for (int j = 0; j < calificaciones.length; j++) {

                System.out.println("\nMateria " + (j + 1));

                System.out.print("Ingrese asignatura: ");
                String asig = tcl.nextLine();

                System.out.print("Ingrese nota: ");
                double nota = tcl.nextDouble();

                tcl.nextLine();

                // guardar objeto
                calificaciones[j] =
                        new Calificacion(asig, nota);
            }

            // crear objeto estudiante
            estudiantes[i] =
                    new LibretaCalificaciones(nombre,
                            calificaciones);
        }

        // MOSTRAR REPORTES
        System.out.println("\n\n======= REPORTES =======");

        for (int i = 0; i < estudiantes.length; i++) {

            estudiantes[i].mostrarDatos();

            System.out.println();
        }
    }
}
