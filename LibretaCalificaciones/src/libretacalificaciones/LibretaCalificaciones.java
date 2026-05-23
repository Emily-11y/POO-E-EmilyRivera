
package libretacalificaciones;

public class LibretaCalificaciones {
    
    private String nombreEstudiante;
    private Calificacion[] calificaciones;
    private double promedio;
    private String promedioCualitativo;

    public LibretaCalificaciones(String nombreEstudiante,
                                 Calificacion[] calificaciones) {
        
        this.nombreEstudiante = nombreEstudiante;
        this.calificaciones = calificaciones;
        
        calcularPromedio();
        calcularCualitativo();
    }

    // Método promedio
    public void calcularPromedio() {
        
        double suma = 0;

        for (int i = 0; i < calificaciones.length; i++) {
            suma = suma + calificaciones[i].getNota();
        }

        promedio = suma / calificaciones.length;
    }

    // Método cualitativo
    public void calcularCualitativo() {

        if (promedio >= 0 && promedio <= 3.09) {
            promedioCualitativo = "Regular";

        } else if (promedio >= 3.1 && promedio <= 5.09) {
            promedioCualitativo = "Insuficiente";

        } else if (promedio >= 5.1 && promedio <= 7.09) {
            promedioCualitativo = "Bueno";

        } else if (promedio >= 7.1 && promedio <= 9.09) {
            promedioCualitativo = "Muy bueno";

        } else {
            promedioCualitativo = "Sobresaliente";
        }
    }

    // Método mostrar
    public void mostrarDatos() {

        System.out.println("------ LIBRETA DE CALIFICACIONES ------");
        System.out.println("Nombre: " + nombreEstudiante);

        System.out.println("Calificaciones:");

        for (int i = 0; i < calificaciones.length; i++) {

            System.out.println(
                    calificaciones[i].getAsignatura()
                    + " [" + calificaciones[i].getNota() + "]");
        }

        System.out.printf("Promedio calificación: %.2f\n", promedio);

        System.out.println("Promedio cualitativo: "
                + promedioCualitativo);
    }
}
