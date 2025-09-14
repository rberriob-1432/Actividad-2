package com.mycompany.vehiculo;

public class Moto extends Vehiculo {

    public Moto(String marca) {
        super(marca);
    }

    @Override
    public void Informacion() {
        System.out.println("Moto de marca: " + marca);
    }
}