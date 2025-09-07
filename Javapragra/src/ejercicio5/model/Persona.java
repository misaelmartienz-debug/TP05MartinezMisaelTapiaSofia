package ejercicio5.model;

import java.time.LocalDate;
import java.time.Period;

public class Persona {
    private String dni;
    private String nombre;
    private LocalDate fechaDeNac;
    private String provincia;

//Constructor por defecto
public Persona(){}


// Constructor Parametrizado 
public Persona(String dni, String nombre, LocalDate fechaDeNac, String provincia ){
   this.dni=dni;
   this.nombre=nombre;
   this.fechaDeNac=fechaDeNac;
   this.provincia=provincia;
}

//Constructor Parcial con JUJUY en provincia
public Persona(String dni, String nombre, LocalDate fechaDeNac){
    this.dni=dni;
    this.nombre=nombre;
    this.fechaDeNac=fechaDeNac;
    this.provincia= "Jujuy";

}


// Getters y Setters
public String getdni(){
return dni;}
public void setdni (String dni){this.dni=dni;}

public String getnombre()
{return nombre;}
public void setnombre (String nombre){this.nombre=nombre;}

public LocalDate getfechaDeNac()
{return fechaDeNac;}
public void setfechaDeNac (LocalDate fechaDeNac) {this.fechaDeNac=fechaDeNac;}

public String getprovincia()
{return provincia;}
public void setprovincia (String provincia)  {this.provincia=provincia;}


// Calculo de la edad
public int calcDeEdad (){
    if (fechaDeNac== null){
    return 0;}
  return Period.between(fechaDeNac, LocalDate.now()).getYears();
}


// Verificacion de si es mayor de edad
public boolean esMayorDeEdad(){
    return calcDeEdad()>=18;
}



// Mostrar datos
public void mostrarDatos(){
    System.out.println("|||||||||||||||||||");
    System.out.println("DNI:"+dni);
    System.out.println("Nombre:"+nombre);

    int edad=calcDeEdad();
    if (fechaDeNac== null){
        System.out.println("No ingreso se obtuvo valores para calcular edad");}
    System.out.println("Fecha De Nacimiento:"+fechaDeNac);
    System.out.println("Provincia:"+provincia);
    System.out.println("Edad:"+edad);

    //Condicional si se cumple o no el estado de esMayorDeEdad  
    if (esMayorDeEdad()){
        System.out.println("Usted es mayor de Edad");
    } else {
        System.out.println("Usted es menor de Edad");
    }
    System.out.println("||||||||||||||||||||");
  }   
}
//fin

