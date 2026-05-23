
package vista;
import modelo.lectura;
import modelo.libro;
public class PatronMVC {

    public static void main(String[] args) {
        VistaDeLibro v1 = new VistaDeLibro();
        v1.menu();
        /*
        ROMPE LAS HUERISTICAS 
        */
        lectura l = new lectura();
        l.leer();
        
        libro lb = new libro();
        
        lb.insertarLibro();
        
    }
    
}
