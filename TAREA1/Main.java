public class Main {
    public static void main(String[] args) {
        // --- LIBRO 1: COMEDIA ---
        Libro libro1 = new Libro();
        libro1.id = 1;
        libro1.titulo = "La importancia de llamarse Ernesto";
        libro1.autor = "Oscar Wilde";
        libro1.tipo = "Comedia";
        libro1.totalPaginas = 120;
        libro1.paginasLeidas = 60;
        libro1.precio = 15.0;

        // --- LIBRO 2: CIENCIA FICCIÓN ---
        Libro libro2 = new Libro();
        libro2.id = 2;
        libro2.titulo = "Dune";
        libro2.autor = "Frank Herbert";
        libro2.tipo = "Ciencia Ficción";
        libro2.totalPaginas = 700;
        libro2.paginasLeidas = 215;
        libro2.precio = 30.0;

        // --- LIBRO 3: ROMANCE ---
        Libro libro3 = new Libro();
        libro3.id = 3;
        libro3.titulo = "Orgullo y Prejuicio";
        libro3.autor = "Jane Austen";
        libro3.tipo = "Romance";
        libro3.totalPaginas = 400;
        libro3.paginasLeidas = 100;
        libro3.precio = 20.0;

        // --- IMPRESIÓN DE RESULTADOS ---
        System.out.println("SISTEMA DE GESTIÓN DE LIBROS");
        System.out.println("============================");

        // Resultados Libro 1
        System.out.println("ID: " + libro1.id + " | Género: " + libro1.tipo);
        System.out.println("Título: " + libro1.titulo);
        System.out.println("Progreso: " + libro1.calcularPorcentajeProgreso() + "%");
        System.out.println("Páginas restantes: " + libro1.paginasRestantes());
        System.out.println("Precio final (10% desc): $" + libro1.calcularPrecioConDescuento(10.0));
        System.out.println("----------------------------");

        // Resultados Libro 2
        System.out.println("ID: " + libro2.id + " | Género: " + libro2.tipo);
        System.out.println("Título: " + libro2.titulo);
        System.out.println("Progreso: " + libro2.calcularPorcentajeProgreso() + "%");
        System.out.println("Páginas restantes: " + libro2.paginasRestantes());
        System.out.println("Precio final (10% desc): $" + libro2.calcularPrecioConDescuento(10.0));
        System.out.println("----------------------------");

        // Resultados Libro 3
        System.out.println("ID: " + libro3.id + " | Género: " + libro3.tipo);
        System.out.println("Título: " + libro3.titulo);
        System.out.println("Progreso: " + libro3.calcularPorcentajeProgreso() + "%");
        System.out.println("Páginas restantes: " + libro3.paginasRestantes());
        System.out.println("Precio final (10% desc): $" + libro3.calcularPrecioConDescuento(10.0));
    }
}