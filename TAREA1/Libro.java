
    // Clase Libro
public class Libro {
    // Atributos públicos
    public int id;
    public String titulo;
    public String autor;
    public String tipo; // Comedia, Ciencia Ficción, Romance
    public int totalPaginas;
    public int paginasLeidas;
    public double precio;

    // Método para calcular el progreso de lectura
    public double calcularPorcentajeProgreso() {
        return ((double) paginasLeidas / totalPaginas) * 100;
    }

    // Método para calcular cuántas páginas faltan
    public int paginasRestantes() {
        return totalPaginas - paginasLeidas;
    }

    // Método para calcular el precio con un descuento aplicado
    public double calcularPrecioConDescuento(double porcentajeDescuento) {
        double descuento = precio * (porcentajeDescuento / 100);
        return precio - descuento;
    }
}

