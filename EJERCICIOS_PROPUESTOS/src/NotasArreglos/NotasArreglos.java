
package NotasArreglos;
public class NotasArreglos {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.leerAlumnos();
                case 2 -> metodos.leerCursos();
                case 3 -> metodos.cargarNotas();
                case 4 -> metodos.consultarNota();
                case 5 -> metodos.recorrerMatriz();
            }
        } while (opc != 0);
    }
}

