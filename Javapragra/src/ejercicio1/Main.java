package ejercicio1;

public class Main{
    public static void main(String[] args) {
        String pais = "Colombia";
        int edad = 24;
        double altura = 70.5;
        double precio = 12.5;
        String telefono = "3884473282";
        double coseno = Math.cos(0.5);
        int num1 = 8;
        int num2 = 5;
        int num3 = 1;
        int num4 = 20;
        int num5 = 9;
        double promedio = (num1 + num2 + num3 + num4 + num5) / 5.0;

        System.out.println("Edad: " + edad);
        System.out.println("Nombre del pais:" + pais);
        System.out.println("Altura: " + altura);
        System.out.println("Precio: " + precio);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Coseno de 0.5: " + coseno);
        System.out.println("Números: " + num1 + ", " + num2 + ", " + num3 + ", " + num4 + ", " + num5);
        System.out.println("El promedio es: " + promedio);
    }
}