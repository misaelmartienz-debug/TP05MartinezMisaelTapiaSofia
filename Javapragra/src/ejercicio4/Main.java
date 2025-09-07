package ejercicio4;

import java.util.Scanner;

public class Main {
    public static void main(final String[] args) {

        final Scanner sc= new Scanner(System.in);

        System.out.println("Para poder hacer tu tabla de multiplicar");

        System.out.println("Ingrese un numero entre  1 al 9");
       
        final int numero= sc.nextInt();
       
        //La condicion 
        if (numero<1 || numero>9)
        
        //Si se cumple la condicion no se podra realizar 
        {System.out.println("No puedo hacer tu tabla porque no respeta los rangos requeridos");}
        
        //Si no se cumple la condicion realizara la tabla de multiplicar
        else{System.out.println("Aqui esta tu tabla de multiplicar del"+numero);
     
        for (int i= 1; i<=10; i++ )
    
        { System.out.println(numero+"*"+i+"="+(numero*i));}}
 sc.close();
}
}
