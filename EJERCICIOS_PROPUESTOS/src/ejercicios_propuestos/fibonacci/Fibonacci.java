
package ejercicios_propuestos.fibonacci;
public class Fibonacci {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.generarSerie();
                case 2 -> metodos.recorrerArreglo();
            }

        } while (opc != 0);
    }
}
