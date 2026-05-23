
package MatrizTranspuestaDS;
public class TranspuestaSecundaria {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.generarMatriz();
                case 2 -> metodos.transpuestaSecundaria();
                case 3 -> metodos.recorrerMatriz();
            }
        } while (opc != 0);
    }
}  
