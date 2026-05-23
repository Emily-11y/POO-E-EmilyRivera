
package MultiMatrices;
public class MultiMatrices {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.leerMatrices();
                case 2 -> metodos.multiplicarMatrices();
                case 3 -> metodos.recorrerMatrices();
            }
        } while (opc != 0);
    }
}
