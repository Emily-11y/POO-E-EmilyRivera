import java.util.Scanner;
public class ejecutor {
    Scanner entrada;
    int[] myArreglo;
    int ev;


    public ejecutor(){
        this.entrada = new Scanner(System.in);
        this.myArreglo = new int[10];
        this.ev = 0;
    }
    
    public int menu(){
        System.out.println("MENU PRINCIPAL");
        System.out.println("[1] Ingrese su arreglo para (leerlo): ");
        System.out.println("[2] Ingresar su dato para el arreglo ");
        System.out.println("[3] Búsqueda Secuencial ");
        System.out.println("[4] Eliminar Dato: ");
        System.out.println("[5] Inserta unico numero: ");
        System.out.println("[6] Ingresar dato unico, sin repetir: ");
        System.out.println("[6] Insertar datos de forma ordenada: ");
        return entrada.nextInt();
    }

    public void leerArreglo(){
        for (int i = 0; i < myArreglo.length; i++) {
            System.out.println("Ingrese el valor de la posicion: "+ i);
            myArreglo[i]= entrada.nextInt();
        }
        ev = myArreglo.length;
    }

    public void leerControlado(){
        if (ev < myArreglo.length){
            System.out.println("Ingrese elemento: ");
            myArreglo[ev] = entrada.nextInt();
            ev++;
        }else{
            System.out.println("No hay espacio");
        }

    }

    public int busqSec(int n){
        for (int i = 0; i < ev; i++) {
            if(myArreglo[i]==n){
                return i;
            }
        }
        return -1;
    }
    public void secuencial(){
        int n, pos;
        System.out.println("Ingrese número a buscar");
        n= entrada.nextInt();
        pos = busqSec(n);
        if(pos != -1){
            System.out.println("Encontrado en la posicion " + pos);
        }else{
            System.out.println("No está....");
        }
    }

    public void recorreIzq(int pos){
        for (int i = pos; i < ev -1; i++) {
            myArreglo[i]= myArreglo[i+1];
        }
    }

    public void eliminar(){
        int n, pos;
        System.out.println("Ingrese el dato a eliminar");
        n = entrada.nextInt();
        pos = busqSec(n);
        if (pos != -1) {
            recorreIzq(pos);
            ev--;
        } else {
            System.out.println("No esta...");
        }
    }

    public void recorreDerc(int pos){
        for ( int i = ev; i > pos; i--) {
            myArreglo[i] = myArreglo[i-1];
        }
    }

    public void insertarInicio(){
        if (ev < myArreglo.length){
            recorreDerc(0);
            myArreglo[0]= entrada.nextInt();
            ev++;          
        }else{
            System.out.println("No hay espacio");
        }
    }

    public void insertUnic(){//no permite repetir numeros
        int n = entrada.nextInt();
        if(ev< myArreglo.length){
            if(busqSec(n)==-1){
                myArreglo[ev]=n;
                ev++;
            } else {
                System.out.println("Ya existe...");
            }
        } else {
            System.out.println("No Hay Espacio...");
        }
    }

    //insertar datos de forma ordenada 
    public void insertOrdenado(){
    if (ev < myArreglo.length){
        int i = 0, num;

        System.out.println("Ingrese elemento a insertar: ");
        num = entrada.nextInt();

        // 1. Buscar posición correcta
        while ((i < ev) && (num > myArreglo[i])) {
            i++;
        }

        // 2. Mover a la derecha desde esa posición
        recorreDerc(i);

        // 3. Insertar
        myArreglo[i] = num;
        ev++;

    } else {
        System.out.println("No hay espacio");
    }
}
    
}



