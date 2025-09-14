import com.mycompany.vehiculo.Vehiculo;
import com.mycompany.vehiculo.Moto;

public class Main {
    public static void main(String[] args) {
        Vehiculo carro = new Vehiculo("Toyota");
        carro.Informacion();

        Moto moto = new Moto("Yamaha");
        moto.Informacion();
    }
}
