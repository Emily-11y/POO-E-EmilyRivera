package ejercicios_propuestos;
public class Factorial{

    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.leerArreglo();
                case 2 -> metodos.calcularFactoriales();
                case 3 -> metodos.imprimirArreglos();
            }
        } while (opc != 0);
    }
}