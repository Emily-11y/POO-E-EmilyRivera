public class main2 {
    public static void main(String[] args) {

        libros libro1 = new libros(1, "Dune", 30.0,
                "Frank Herbert", "Ciencia Ficción", 700, 215);

        libros libro2 = new libros(2, "Orgullo y Prejuicio", 20.0,
                "Jane Austen", "Romance", 400, 100);

        System.out.println("=== SISTEMA DE LIBROS ===");

        mostrarLibro(libro1);
        mostrarLibro(libro2);
    }

    public static void mostrarLibro(libros libro) {
        System.out.println("ID: " + libro.getId());
        System.out.println("Título: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor());
        System.out.println("Género: " + libro.getTipo());
        System.out.println("Progreso: " + libro.calcularProgreso() + "%");
        System.out.println("Páginas restantes: " + libro.paginasRestantes());
        System.out.println("Precio con descuento: $" +
                libro.calcularPrecioConDescuento(10));
        System.out.println("---------------------------");
    }
}