
package red.de.carga.de.vehículos.eléctricos;

public class Bateria {
    
    private double capacidadActual;
    private double capacidadMax;
    private int estadoSalud;

    // constructor 
    public Bateria(double capacidadMax, int estadoSalud) {
        this.capacidadMax = capacidadMax;
        this.capacidadActual = capacidadMax;
        this.estadoSalud = estadoSalud;
    }
    
    public double getCapacidadActual() {
        return capacidadActual;
    }

    public int getEstadoSalud() {
        return estadoSalud;
    }

    public double getCapacidadMax() {
        return capacidadMax;
    }
    

    public void setCapacidadActual(double capacidadActual) {
        this.capacidadActual = capacidadActual;
    }

    public void setEstadoSalud(int estadoSalud) {
        this.estadoSalud = estadoSalud;
    }

    public void setCapacidadMax(double capacidadMax) {
        this.capacidadMax = capacidadMax;
    }
    
    //metodos 
    
    public void usar(double cantidad){
        capacidadActual -= cantidad;
        if(capacidadActual < 0)
            capacidadActual=0;
    }
    
    public void cargar(double cantidad){ 
    if(cantidad <= 0){
        System.out.println("Cantidad inválida");
        return;
    }

    double espacioDisponible = capacidadMax - capacidadActual;

    if(cantidad > espacioDisponible){
        capacidadActual = capacidadMax;
    } else {
        capacidadActual += cantidad;
    }

    if(estadoSalud > 0){
        estadoSalud--;
    }
}
    
    
    
}
