package com.mycompany.vehiculo;
public class Vehiculo {

public void Mover(){
    System.out.println("Un carro moviendose");
}
}
class Bicicleta extends Vehiculo{
    
    @Override
    public void Mover(){
        System.out.println("Bicicleta moviendose ");
    }
}
    

class main{
    public static void main(String[] args) {
Vehiculo carro=new Vehiculo();
Bicicleta bici = new Bicicleta();

carro.Mover();
bici.Mover();


    }
}
