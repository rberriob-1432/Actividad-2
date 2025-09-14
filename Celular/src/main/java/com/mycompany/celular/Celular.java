package com.mycompany.celular;

public class Celular {
    public void encender() {
        System.out.println("El celular se está encendiendo...");
    }
}

// Intento incorrecto: se cambia la firma del método (ahora recibe un parámetro)
class Smartphone extends Celular {
    public void encender(String usuario) {  
        System.out.println("El smartphone de " + usuario + " se está encendiendo...");
    }
}
