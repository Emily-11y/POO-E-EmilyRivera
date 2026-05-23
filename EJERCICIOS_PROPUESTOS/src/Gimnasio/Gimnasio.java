
package Gimnasio;
public class Gimnasio {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.leerClientes();
                case 2 -> metodos.registrarAsistencia();
                case 3 -> metodos.recorrerMatriz();
                case 4 -> metodos.clientesDescuento();
            }
        } while (opc != 0);
    }
}

