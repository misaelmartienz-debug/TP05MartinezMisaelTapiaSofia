package ejercicio5.main;

import ejercicio5.model.Persona;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        //Constructores por defecto
        Persona persona1 = new Persona();
        persona1.setdni("12345678");
        persona1.setnombre("Juan Pérez");
        persona1.setfechaDeNac(LocalDate.of(2005, 5, 20));
        persona1.setprovincia("Buenos Aires");
        persona1.mostrarDatos();

        //Constructores parametrizado 
        Persona persona2 = new Persona("87654321", "Ana Gómez", LocalDate.of(1990, 8, 15), "Córdoba");
        persona2.mostrarDatos();

        // Constructor con provincia "Jujuy"
        Persona persona3 = new Persona("45678912", "Carlos Ruiz", LocalDate.of(1985, 2, 10));
        persona3.mostrarDatos();
    }
}

