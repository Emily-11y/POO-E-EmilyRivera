
package numprimos;
public class ArrayNumPrimo {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.generarPrimos();
                case 2 -> metodos.recorrerArreglo();
            }
        } while (opc != 0);
    }
}
    

