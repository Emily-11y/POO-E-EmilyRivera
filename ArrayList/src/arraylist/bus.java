
package arraylist;

public class bus {
    private String id; 
    private String placa;
    private String color;
    private int capacidad;

    public bus(String id, String placa, String color, int capacidad) {
        this.id = id;
        this.placa = placa;
        this.color = color;
        this.capacidad = capacidad;
    }

    public String getId() {
        return id;
    }

    public String getPlaca() {
        return placa;
    }

    public String getColor() {
        return color;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    
    
    
    
}
