
package red.de.carga.de.vehículos.eléctricos;

public class VehiculoElectrico {
    private String marca;
    private String modelo;
    private Bateria bat;

    
    public VehiculoElectrico(String marca, String modelo, double capacidadMax, int salud){
        this.marca=marca;
        this.modelo=modelo;
        this.bat = new Bateria(capacidadMax, salud);
    }
  
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public Bateria getBat() {
        return bat;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setBat(Bateria bat) {
        this.bat = bat;
    }
    
    //metodos
    public void cargar(double kwh) {
        bat.cargar(kwh);
    }
    
    public void usar(double cantidad){
        bat.usar(cantidad);
    }

    public void mostrarEstado(){
        System.out.println("Vehiculo: " + marca + " " + modelo);
        System.out.println("Carga actual: " + bat.getCapacidadActual() + " kWh");
        System.out.println("Salud batería: " + bat.getEstadoSalud() + "%");
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
