
package ConObjetos;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        String nombre, materia;
        double nota;
        int n;
        Materia [] mat;
        
        //1. Ingreso de datos
        System.out.println("=====================");
        System.out.println("Ingrese nombre del estudiante: ");
        nombre = tcl.nextLine();
        System.out.println("Ingrese cantidad de materias: ");
        n = tcl.nextInt();
        System.out.println("=====================");
        mat = new Materia[n];
        
        for (int i = 0; i < mat.length; i++) {
            tcl.nextLine();
            System.out.print("Ingrese el nombre de la materia: ");
            materia = tcl.nextLine();
            System.out.print("Ingrese la calificación");
            nota = tcl.nextDouble();
            
            Materia mt = new Materia(materia, nota);
            mat[i] = mt;
        }
        
        Libreta L1 = new Libreta(nombre, mat);
        System.out.println("===========================");
        
        //2. Invocar metodos
        L1.calcularPromedio();
        L1.calcularPromedioCualitativo();
        
        //3.Presentar resultados
        System.out.println("El alumno " + L1.getNombreEstudiante()+ "tiene un promedio de " + L1.getPromedio()+
                "equivalente a " + L1.getPromedioCualitativo());
        

        
//        Materia m1 = new Materia("POO", 7);
//        Materia m2 = new Materia("Física", 9);
//        Materia m3 = new Materia("Cálculo", 10);
//        Materia m4 = new Materia("Álgebra", 4);
//        
//        System.out.println("Ingrese nombre del alumno ");
//        String nombre = tcl.nextLine();
//       
//        //agrego objetos materia en el arreglo de objetos
//        Libreta[] notasMateria = new Libreta[4];
//        
//        for (int i = 0; i < notasMateria.length; i++) {
//            
//        }
        
        
        
        
        
        
    }
}
