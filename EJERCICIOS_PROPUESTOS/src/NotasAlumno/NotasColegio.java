package NotasAlumno;
public class NotasColegio {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.cargarNotas();
                case 2 -> metodos.recorrerMatriz();
            }
        } while (opc != 0);
    }
}
