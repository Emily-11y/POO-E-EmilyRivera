public class cadenas {
    public static void main(String[] args) {
        int opc;
        metodos metodos = new metodos();
        do {
            opc=metodos.menu();
        switch (opc) {
            case 1:
                metodos.carXcar();
                break;
            case 2:
                metodos.contarCar();
                break;
            case 3:
                metodos.palindromo();
                break;
            case 4  :
                metodos.contarVocales();
                break;
            case 5  :
                metodos.reducirCadena();
                break;
            case 6 :
                System.out.println("SALIENDO DEL SISTEMA");
                break;
            default:
                break;
        }
        } while (opc != 0);
        
    }
}
