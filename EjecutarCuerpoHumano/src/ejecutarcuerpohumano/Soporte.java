
package ejecutarcuerpohumano;
    
public class Soporte {
    private String numSerie;
    private String material;
    private double tamanio;
    
    //metodos get y set 

    public String getNumSerie() {
        return numSerie;
    }

    public String getMaterial() {
        return material;
    }

    public double getTamanio() {
        return tamanio;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
    }
    
    //metodos
    public boolean parar(){
        if(tamanio >=170 ){            
            return true;
        }else{
            return false;
        }
    }
    
    
    
    
    
    
}
