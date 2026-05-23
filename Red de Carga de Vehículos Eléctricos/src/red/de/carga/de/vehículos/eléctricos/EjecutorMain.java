package red.de.carga.de.vehículos.eléctricos;

public class EjecutorMain {

    public static void main(String[] args) {

        VehiculoElectrico v1 = new VehiculoElectrico("TOYOTA", "Camioneta", 20.0, 95);
        VehiculoElectrico v2 = new VehiculoElectrico("MERCEDES Benz", "Bus", 40.0, 98);
        VehiculoElectrico v3 = new VehiculoElectrico("CHEVROLET", "Auto", 10.0, 90);

        EstacionDeCarga est = new EstacionDeCarga(3);

        est.registrarVehiculo(v1);
        est.registrarVehiculo(v2);
        est.registrarVehiculo(v3);

        System.out.println("--- ESTADO INICIAL ---");
        est.mostrarVehiculos();

        System.out.println("\n--- CONSUMO DE ENERGIA ---");
        v1.usar(5);
        v2.usar(10);
        v3.usar(3);

        est.mostrarVehiculos();

        System.out.println("\n--- CARGANDO VEHICULOS ---");
        est.suministrarEnergia();

        System.out.println("\n--- ESTADO FINAL ---");
        est.mostrarVehiculos();
    }
    
}
