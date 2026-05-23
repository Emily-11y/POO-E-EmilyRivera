
package red.de.carga.de.vehículos.eléctricos;

public class EstacionDeCarga {
    private VehiculoElectrico[] listVehiculos;
    private int contador;

    public EstacionDeCarga(int tamaño) {
        // Capacidad para 3 vehiculos
        this.listVehiculos = new VehiculoElectrico[tamaño];
        this.contador = 0;
    }
    
    public void registrarVehiculo(VehiculoElectrico v) {
        if (contador < listVehiculos.length) {//verifica espacio
            listVehiculos[contador] = v;
            contador++;
        } else {
            System.out.println("No hay espacio para más vehículos");
        }
    }
    
    public void suministrarEnergia() {
        for (int i = 0; i < contador; i++) {
            listVehiculos[i].cargar(15.0);
        }
    }

    public void mostrarVehiculos() {
        for (int i = 0; i < contador; i++) {
            System.out.println("\n--- VEHÍCULO " + (i + 1) + " ---");
            listVehiculos[i].mostrarEstado();
        }
    }
 
}
