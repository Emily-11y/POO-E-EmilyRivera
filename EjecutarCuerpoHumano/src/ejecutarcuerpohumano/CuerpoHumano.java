
package ejecutarcuerpohumano;

public class CuerpoHumano {
    private String serieCH;
    private double tamanio;
    private String color;
    private String peso;
    private double precio;  //precio solo va a tener get por ser calculado
    private String material;
    private Cerebro c;
    private Pulmones p;
    private Soporte s;
  
    //los devuelve por referencia get.
    //get. objeto -----por referencia
    //lo pasa completo con todos lo atributos 
    //cuando es this--nombre el objeto igual al de atributo

    public String getSerieCH() {
        return serieCH;
    }

    public double getTamanio() {
        return tamanio;
    }

    public String getColor() {
        return color;
    }

    public String getPeso() {
        return peso;
    }

    public double getPrecio() {
        return precio;
    }

    public String getMaterial() {
        return material;
    }

    public Cerebro getC() {
        return c;
    }

    public Pulmones getP() {
        return p;
    }

    public Soporte getS() {
        return s;
    }

    public void setSerieCH(String serieCH) {
        this.serieCH = serieCH;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void setC(Cerebro c) {
        this.c = c;
    }

    public void setP(Pulmones p) {
        this.p = p;
    }

    public void setS(Soporte s) {
        this.s = s;
    }
    
    public void calcularPrecio(){
        if(material.equals("Plastico")){
            precio = 200;
        }else{
            precio = 25;
        }
    }
    
}
