
package ejecutarcuerpohumano;

public class Cerebro {
    private String idCerebro;
    private int numNeuronas;
    private String color;
    private String forma;
    private String estado;

    public String getIdCerebro() {
        return idCerebro;
    }

    public int getNumNeuronas() {
        return numNeuronas;
    }

    public String getColor() {
        return color;
    }

    public String getForma() {
        return forma;
    }

    public String getEstado() {
        return estado;
    }

    public void setIdCerebro(String idCerebro) {
        this.idCerebro = idCerebro;
    }

    public void setNumNeuronas(int numNeuronas) {
        this.numNeuronas = numNeuronas;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
    //metodos
    public void pensar(){
        if(numNeuronas <= 100){
            System.out.println("Coeficiente intelectual Bueno");
        } else if(numNeuronas <=150 ){
             System.out.println("Coeficiente intelectual Muy Bueno");
        }else {
            System.out.println("Coeficiente intelectual Excelente");
        }
    }
    
    
    
    
    
    
    
}
