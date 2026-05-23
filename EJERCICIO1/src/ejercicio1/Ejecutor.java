
package ejercicio1;

import java.util.Scanner;

public class Ejecutor {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        String nom, ciudad;
        int numDoc, numCam;
        double pres;
        System.out.println("MENU");
        System.out.println("Ingrese opción: ");
        System.out.println("1. Crear hospital en Quito");
        System.out.println("2. Crear hospital en Quito y con 250000,10");
        System.out.println("3. Crear hospitales en cualuiqr lugar de Ecuador");
        int opc = tcl.nextInt();
        
        switch (opc) {
            case 1:
                tcl.nextLine(); 
                System.out.println("Ingrese nombre hospital: "); nom = tcl.nextLine();
                System.out.println("Ingrese numero de doctores: "); numDoc = tcl.nextInt();
                System.out.println("Ingrese numero de camas: "); numCam = tcl.nextInt();
                System.out.println("Ingrese presupuesto: "); pres = tcl.nextDouble();
                Hospital h1 = new Hospital(nom,numCam,numDoc,pres);
                //imprimir result 
                System.out.println("---------HOSPITAL CREADO--------------");
                System.out.printf("Nombre Hospital: %s\n"
                                    +"Ciudad Hospital: %s\n"
                                    +"Ciudad Numero Doc: %d\n"
                                    +"Ciudad Numero Camas: %d\n"
                                    +"Presupuesto: %.2f\n", h1.getNombreHos(), h1.getCiudadHos(), h1.getNumDoc(), h1.getNumCam(), h1.getPresuAnual());
                break;
            case 2:
                tcl.nextLine(); 
                System.out.println("Ingrese nombre hospital: "); nom = tcl.nextLine();
                System.out.println("Ingrese numero de doctores: "); numDoc = tcl.nextInt();
                System.out.println("Ingrese numero de camas: "); numCam = tcl.nextInt();
                Hospital h2 = new Hospital(nom,numCam,numDoc);
                System.out.printf("Nombre Hospital: %s\n"
                                    +"Ciudad Hospital: %s\n"
                                    +"Ciudad Numero Doc: %d\n"
                                    +"Ciudad Numero Camas: %d\n"
                                    +"Presupuesto: %.2f\n", h2.getNombreHos(), h2.getCiudadHos(), h2.getNumDoc(), h2.getNumCam(), h2.getPresuAnual());
                break;
            case 3:
                tcl.nextLine(); 
                System.out.println("Ingrese nombre hospital: "); nom = tcl.nextLine();
                System.out.println("Ingrese ciudad del hospital: "); ciudad = tcl.nextLine();
                System.out.println("Ingrese numero de doctores: "); numDoc = tcl.nextInt();
                System.out.println("Ingrese numero de camas: "); numCam = tcl.nextInt();
                System.out.println("Ingrese presupuesto: "); pres = tcl.nextDouble();
                Hospital h3 = new Hospital(nom,ciudad,numCam,numDoc,pres);
                System.out.printf("Nombre Hospital: %s\n"
                                    +"Ciudad Hospital: %s\n"
                                    +"Ciudad Numero Doc: %d\n"
                                    +"Ciudad Numero Camas: %d\n"
                                    +"Presupuesto: %.2f\n", h3.getNombreHos(), h3.getCiudadHos(), h3.getNumDoc(), h3.getNumCam(), h3.getPresuAnual());
                break;
            default:
                throw new AssertionError();
        }
        
        
        
        
        
        
        
    }
    
}
