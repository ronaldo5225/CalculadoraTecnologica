
package calculadoratecnologica;

import java.util.Scanner;


public class CalculadoraTecnologica {

   
    public static void main(String[] args) {
        System.out.println("bienvenido ronaldo mosquera");
        int n1,n2;
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese primer numero");
        n1 = sc.nextInt();
        
        System.out.println("ingrese segundo numero");
        n2 = sc.nextInt ();
        
        int suma = n1+n2;
        int resta = n1-n2;
        
        System.err.println("la suma es "+ suma);
        System.err.println("la resta es"+ resta);
        
    }
    
}
