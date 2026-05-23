public class arreglos {
    public static void main(String[] args) {
        ejecutor metodos = new ejecutor();

     int opc= metodos.menu();

     switch (opc) {
        case 1:
            metodos.leerArreglo();
            break;
        case 2:
            metodos.leerControlado();
            break;
        case 3:
            metodos.secuencial();
            break;
        default:
            break;
     }


    }
}
