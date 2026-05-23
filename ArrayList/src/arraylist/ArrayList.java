
package arraylist;
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayList {

    public static void main(String[] args) {
        //crear ArrayList
      ArrayList <bus>  buses = new ArrayList <> ();
        
      buses.add(new bus("bus01","LBC1234","Azyl", 40));
      buses.add(new bus("bus02","LBC876","Verde", 50));
       
      //Nueva forma de aÑADIR AL ARRAY
      bus b = new bus ("bus02","LBC876","Verde", 50);
      buses.add(b);
      //recorrer el arreglo dinámico de objetos  
      for (int i = 0; i < buses.size(); i++) {
            System.out.println("La placa de los buses es: " + buses.get(i).getPlaca());
        }
        
       Scanner tcl = new Scanner(System.in);
        
       String opcion;

        do {

            System.out.println("=== INGRESO DE BUSES ===");

            System.out.print("Ingrese codigo: ");
            String codigo = tcl.nextLine();

            System.out.print("Ingrese placa: ");
            String placa = tcl.nextLine();

            System.out.print("Ingrese color: ");
            String color = tcl.nextLine();

            System.out.print("Ingrese capacidad: ");
            int capacidad = tcl.nextInt();
            tcl.nextLine();

            bus b1 = new bus(codigo, placa, color, capacidad);

            buses.add(b1);

            System.out.print("Desea ingresar otro bus? (s/n): ");
            opcion = tcl.nextLine();

        } while(opcion.equalsIgnoreCase("s"));

        System.out.println("\n=== LISTA DE BUSES ===");

        for(int i = 0; i < buses.size(); i++) {
            System.out.println("\nBus #" + (i + 1));
            System.out.println(buses.get(i));
        }
    }
}
        
  

