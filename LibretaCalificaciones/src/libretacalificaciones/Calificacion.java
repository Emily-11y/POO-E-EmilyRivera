
package libretacalificaciones;
public class Calificacion {

    private String asignatura;
    private double nota;

    // Constructor
    public Calificacion(String asignatura, double nota) {
        this.asignatura = asignatura;
        this.nota = nota;
    }

    // Getters
    public String getAsignatura() {
        return asignatura;
    }

    public double getNota() {
        return nota;
    }
}