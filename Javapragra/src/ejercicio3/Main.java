package ejercicio3;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir número al usuario
        System.out.print("Ingrese un número entre 0 y 10: ");
        int numero = sc.nextInt();

        // Validar que esté en el rango [0,10]
        if (numero < 0 || numero > 10) {
            System.out.println("Número fuera de rango. Debe estar entre 0 y 10.");
        } else {
            int factorial = 1;
            int i = numero;

            // Calcular factorial con while
            while (i > 1) {
                factorial *= i;
                i--; // restar en cada interacción
            }

            // Mostrar resultado
            System.out.println("El factorial de " + numero + " es: " + factorial);
        }

        sc.close();
    }
}

