
package ConObjetos;

public class Libreta {
   private String nombreEstudiante; 
   private double promedio;
   private String promedioCualitativo;
   
   //conjunto de arreglos del objetos --> materia
   private Materia[] m;

    public Libreta(String nombreEstudiante, Materia[] m) {
        this.nombreEstudiante = nombreEstudiante;
        this.m = m;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public double getPromedio() {
        return promedio;
    }

    public void calcularPromedio() {
        double suma = 0;
        for (int i = 0; i < m.length; i++) {
            suma = suma + getM()[i].getNota();
        }
        promedio = suma/m.length;
    }

    public String getPromedioCualitativo() {
        return promedioCualitativo;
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

    public Materia[] getM() {
        return m;
    }

    public void setM(Materia[] m) {
        this.m = m;
    }
   
   
   
   
   
   
   
   
   
   
   
   
   
}


