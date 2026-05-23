
package ordenAscendente;
public class ArrayOrdenAscd {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.leerArreglo();
                case 2 -> metodos.verificarOrden();
                case 3 -> metodos.recorrerArreglo();
            }
        } while (opc != 0);
    }
}

