
    public class libros extends Publicacion {
    private String autor;
    private String tipo;
    private int totalPaginas;
    private int paginasLeidas;

    // Constructor
    public libros(int id, String titulo, double precio,
                 String autor, String tipo,
                 int totalPaginas, int paginasLeidas) {
        
        super(id, titulo, precio); // HERENCIA
        this.autor = autor;
        this.tipo = tipo;
        this.totalPaginas = totalPaginas;
        this.paginasLeidas = paginasLeidas;
    }

    // Getters
    public String getAutor() {
        return autor;
    }

    public String getTipo() {
        return tipo;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public int getPaginasLeidas() {
        return paginasLeidas;
    }

    // Métodos propios
    public double calcularProgreso() {
        return ((double) paginasLeidas / totalPaginas) * 100;
    }

    public int paginasRestantes() {
        return totalPaginas - paginasLeidas;
    }
}

