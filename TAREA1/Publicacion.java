
   public class Publicacion {
    // Atributos encapsulados
    private int id;
    private String titulo;
    private double precio;

    // Constructor
    public Publicacion(int id, String titulo, double precio) {
        this.id = id;
        this.titulo = titulo;
        this.precio = precio;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Método común
    public double calcularPrecioConDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100);
    }
} 

