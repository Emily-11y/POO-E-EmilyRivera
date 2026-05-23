
package EjercicioClase;

public class Libreta {
    private String nombreEstudiante;
    private double [] notas;
    private double promedio;
    private String promedioCualitativo;
    
    
    public Libreta(String nombreEstudiante, double[] notas) {
        this.nombreEstudiante = nombreEstudiante;
        this.notas = notas;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public double[] getNotas() {
        return notas;
    }

    public double getPromedio() {
        return promedio;
    }

    public String getPromedioCualitativo() {
        return promedioCualitativo;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public void calcularPromedio() {
        double suma = 0;
        for (int i = 0; i< notas.length; i++) {
            suma = suma+ notas[i];
        }
        
        promedio=suma / notas.length;
    }

    public void calcularPromedioCualitativo() {
        if (promedio >= 0 && promedio < 3.10){
            promedioCualitativo = "REGULAR";
        }else if (promedio >= 3.1 && promedio < 5.10)
            promedioCualitativo = "INSUFICIENTE";
        else if (promedio >= 5.1 && promedio < 7.10)
            promedioCualitativo = "BUENO";
        else if (promedio >= 7.1 && promedio < 9.10)
            promedioCualitativo = "MUY BUENO";
        else if (promedio >= 7.1 && promedio < 8.10)
            promedioCualitativo = "EXCELENTE";
        
    }
    
    
    
   
    
    
    
    
}
