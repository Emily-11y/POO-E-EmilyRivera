
package Aerolinea;
public class Aerolinea {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.verAsientos();
                case 2 -> metodos.ocuparAsiento();
                case 3 -> metodos.liberarAsiento();
            }
        } while (opc != 0);
    }
}

