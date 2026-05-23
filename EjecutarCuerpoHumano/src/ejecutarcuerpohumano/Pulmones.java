
package ejecutarcuerpohumano;

public class Pulmones {
    
    private String idPulmon;
    private int alveolos;
    private String color;
    private String peso;

    public String getIdPulmon() {
        return idPulmon;
    }

    public int getAlveolos() {
        return alveolos;
    }

    public String getColor() {
        return color;
    }

    public String getPeso() {
        return peso;
    }

    public void setIdPulmon(String idPulmon) {
        this.idPulmon = idPulmon;
    }

    public void setAlveolos(int alveolos) {
        this.alveolos = alveolos;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }
    
    //metodos
    public void respirar(){
        System.out.println("Los pulmones utilizan "+ alveolos + "alveolos para respirar");
    }
    
//    public String respirar(){
//        String msn = "Los pulmones utilizan "+ alveolos + "alveolos para respirar";
//    return msn;
//    }
    
    
    
}
