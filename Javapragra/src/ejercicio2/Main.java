package ejercicio2;

import java.util.Scanner; //Llamar a Scanner 

public class Main {
    public static void main(String[] args) {
        //Objeto Scanner para leer por consola

        Scanner sc = new Scanner(System.in);

        // Pedir al usuario un número entero

        System.out.print("Ingrese un número entero: ");

        // numero es la variable y int el tipo va a hacer igual al siguiente int escaneado
        int numero = sc.nextInt();

        // Verificar si es par o impar y mostrar resultado
        // Usamos modulo para la operacion asi vemos el resto 
        if (numero % 2 == 0)
        // if es el condicional
        {
            System.out.println("El número es par. El triple es: " + (numero * 3));
        } 
        
        else 
        
        {
            System.out.println("El número es impar. El doble es: " + (numero * 2));
        }

        // Cerrar el scanner
        sc.close();
    }
}
