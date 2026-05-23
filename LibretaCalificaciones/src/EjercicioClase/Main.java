
package EjercicioClase;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        String nombre;
        int num;
        //ingreso de datos 
        System.out.println("Ingrese las notas del alumno");
        System.out.println("Nombre del alumno"); nombre = tcl.nextLine();
        System.out.println("Ingrese cantidad de notas"); num = tcl.nextInt();
        
        double [] n = new double[num];
        
        //datos arreglo
        for (int i = n.length-1; i >=0; i--) {
            //INGRESAR notas
            System.out.println("INGRESE NOTA " + i+1+ ":");
            n[i]= tcl.nextDouble();
        }
        //crear el objeto
        Libreta l = new Libreta(nombre, n);
        
        //Invocar métodos calcular
        l.calcularPromedio();
        l.calcularPromedioCualitativo();
        
        System.out.println("El alumno " + l.getNombreEstudiante()+ ", tiene de promedio "+ l.getPromedio()+ "que equivale a "+ l.getPromedioCualitativo());
        
        
        
    }
 
}
