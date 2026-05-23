
package NotasAlumnos;
public class NotasAlumnos {
    public static void main(String[] args) {
        Metodos metodos = new Metodos();
        int opc;
        do {
            opc = metodos.menu();
            switch (opc) {
                case 1 -> metodos.generarNotas();
                case 2 -> metodos.mediaAlumno();
                case 3 -> metodos.mediaAsignatura();
                case 4 -> metodos.mediaClase();
                case 5 -> metodos.recorrerMatriz();
            }
        } while (opc != 0);
    }
}
