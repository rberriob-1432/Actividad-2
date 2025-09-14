package com.mycompany.persona;
public class Persona {
String nombre;
public Persona(String nombre){
    this.nombre=nombre;
    
}
public String setNombre(){
    return nombre;
}
public void Saludar(){
    System.out.println("Hola soy una persona y mi nombre es: "+nombre);
}
}
class Estudiante extends Persona{
    
    public Estudiante(String nombre) {
        super(nombre);
    }
    @Override
    public void Saludar(){
        System.out.println("Hola soy un estudiante y mi nombre es: "+nombre);
    }
}
class Docente extends Persona{
    
    public Docente(String nombre) {
        super(nombre);
    }
    @Override
    public void Saludar(){
        System.out.println("Hola soy un profesor y mi nombre es: "+nombre);
    }
    
}
class main{
    public static void main(String[] args) {
Persona p1=new Persona("Carlos");
Persona e1 = new Estudiante("Raúl");
Persona d1 = new Docente("Alonso");
p1.Saludar();
e1.Saludar();
d1.Saludar();

    }
}
