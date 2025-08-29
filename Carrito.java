package JavaTestJunit.test.TallerTestingJava;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private List<String> productos;

    public Carrito(){
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(String producto){
        productos.add(producto);
    }

    public boolean estaVacio(){
        return productos.isEmpty();
    }

    public int getCantidadProductos(){
        return productos.size();
    }
}
