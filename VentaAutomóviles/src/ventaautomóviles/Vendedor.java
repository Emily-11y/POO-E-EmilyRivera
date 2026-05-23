
package ventaautomóviles;


public class Vendedor {

    private String nombre;
    private int edad;
    private double salarioMinimo;
    private int numAutos;
    private double pagoMensual;

    // Constructor
    public Vendedor(String nombre, int edad, double salarioMinimo, int numAutos) {
        this.nombre = nombre;
        this.edad = edad;
        this.salarioMinimo = salarioMinimo;
        this.numAutos = numAutos;

        calcularPagoMensual();
    }

    // Método calcular pago
    public void calcularPagoMensual() {
        pagoMensual = salarioMinimo + (numAutos * 150);
    }

    // Método mostrar datos
    public void mostrarDatos() {
        System.out.println("\n------ DATOS DEL VENDEDOR ------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Salario mínimo: $" + salarioMinimo);
        System.out.println("Número de autos: " + numAutos);
        System.out.println("Pago mensual: $" + pagoMensual);
    }

    // Método para guardar en archivo
    public String guardarArchivo() {

        return "------ DATOS DEL VENDEDOR ------\n"
                + "Nombre: " + nombre + "\n"
                + "Edad: " + edad + "\n"
                + "Salario mínimo: $" + salarioMinimo + "\n"
                + "Número de autos: " + numAutos + "\n"
                + "Pago mensual: $" + pagoMensual + "\n\n";
    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

