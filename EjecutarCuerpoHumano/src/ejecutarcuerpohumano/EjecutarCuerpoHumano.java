
package ejecutarcuerpohumano;

public class EjecutarCuerpoHumano {

    public static void main(String[] args) {
        // 1. Crear objeto Soporte
        Soporte s1 = new Soporte();
        
        //2. Crear objeto Cerebro
        Cerebro c1 = new Cerebro();
        
        //3. Crear objeto Pulmon
        Pulmones pl1 = new Pulmones();
        Pulmones pl2 = new Pulmones();
        
        //4. Crear objeto
        CuerpoHumano cpUno = new CuerpoHumano();
        
        System.out.println("=== Armado del Cuerpo Humano ===");
          //buscase por referencia para llegar a los atributos
    
    //5. Asignar valores 
    s1.setNumSerie("Sop001");
    s1.setMaterial("Plastico");
    s1.setTamanio(0);

    
    c1.setIdCerebro("12345");
    c1.setColor("Rosa");
    c1.setNumNeuronas(400);
    c1.setEstado("Regular");
    c1.setForma("Ovalar");
    
    pl1.setIdPulmon("78975");
    pl1.setAlveolos(40);
    pl1.setPeso("2kg");
    pl1.setColor("Negro");
    
    
    
    cpUno.setSerieCH("CH007");
    cpUno.setColor("Gris");
    cpUno.setMaterial("Caucho");
    cpUno.setTamanio(0);
    cpUno.setPeso("5kg");
    cpUno.setC(c1);  //paso todo el cerebro, pulmon
    cpUno.setP(pl1);
    

        System.out.println("Serie: " + cpUno.getSerieCH());
        System.out.println("Color: " + cpUno.getColor());
        System.out.println("Material: " + cpUno.getMaterial());
        System.out.println("Peso: " + cpUno.getPeso());

        System.out.println("\n--- Cerebro ---");
        System.out.println("Número de neuronas: " + cpUno.getC().getNumNeuronas());
        cpUno.getC().pensar(); // se imprime solo

        System.out.println("\n--- Pulmones ---");
        System.out.println("Cantidad de alveolos: " + cpUno.getP().getAlveolos() + " millones");
    
    
    }
    
    
}
