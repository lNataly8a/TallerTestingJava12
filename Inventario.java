package JavaTestJunit.test.TallerTestingJava;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private int stock;

    public Inventario(){
        this.stock = 0;
    }

    public void agregarStock(int cantidad){
        stock += cantidad;
    }

    public void reducirStock(int cantidad){
        if (cantidad > stock) {
            throw new IllegalArgumentException("No puede reducir más de lo disponible");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("No se puede reducir stock negativo");
        }
        stock -= cantidad;
    }

    public int getStock(){
        return stock;
    }
}
