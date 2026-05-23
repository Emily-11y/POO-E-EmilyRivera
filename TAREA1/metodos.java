import java.util.Scanner;
public class metodos {
    Scanner entrada;

    public metodos(){
        entrada = new Scanner(System.in);
    }

    public int menu(){
        System.out.println("MENÚ PRINCIPAL");
        System.out.println("[1] Imprimir caracter por caracter: ");
        System.out.println("[2] Contar caracter: ");
        System.out.println("[3] Determinar si es palindromo: ");
        System.out.println("[4] Contar Vocales: ");
        System.out.println("[5] Reducir cadena: ");
        System.out.println("[6] Salir: ");
        return entrada.nextInt();
    }

    public String leerCadena(){
        entrada.nextLine();
        System.out.println("Ingrese la cadena a evaluar:");
        return entrada.nextLine();
    }


    public void carXcar(){
        String cadena= leerCadena();
        for (int i= 0; i < cadena.length(); i++) {
            System.out.print(cadena.charAt(i)+ " ");
        }
    }

    public void contarCar(){
        String cadena = leerCadena();
        char caracter;
        System.out.println("Digite el caracter a evaluar:");
        caracter = entrada.nextLine().charAt(0);
        int cont=0;
        for (int i = 0; i < cadena.length(); i++) {
            if(cadena.charAt(i)==caracter){
                cont++;
            }
        }
        System.out.println("Se repite :"+cont+" veces");
    }

    public void palindromo(){
        String cadena = leerCadena();
        cadena = cadena.replace(" ", "").toLowerCase();
        boolean esPalindromo = true;
        for (int i = 0; i < cadena.length()/2; i++) {
            if(cadena.charAt(i)!= cadena.charAt(cadena.length()-1-i)){
                esPalindromo = false;
            }
        }
        if(esPalindromo){
            System.out.println("Es palindromo");
        }else{
            System.out.println("No es palindromo");
        }
    }

    public void contarVocales(){
        String cadena = leerCadena().toLowerCase();
        int cont=0;
        for (int i= 0; i < cadena.length(); i++) {
            if("aeiou".contains(String.valueOf(cadena.charAt(i)))){
                cont++;
            }
        }
        System.out.println("Vocales:"+cont);
    }

    public void reducirCadena(){
        String cadena = leerCadena();

        while(cadena.length()>0){
            System.out.println(cadena);
            cadena = cadena.substring(1, cadena.length()-1);
            if(cadena.length()<=1){
                if(cadena.length()==1){
                    System.out.println(cadena);
                }
             break;
            }
        }
    }
}
