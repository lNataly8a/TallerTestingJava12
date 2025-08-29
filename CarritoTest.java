package JavaTestJunit.test.TallerTestingJava;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CarritoTest {
    private Carrito carrito;

    @Before
    public void setUp() {
        carrito = new Carrito();
    }

    @Test
    public void testCarritoVacio() {
        assertEquals(true, carrito.estaVacio());
    }

    @Test
    public void testCarritoConProducto() {
        carrito.agregarProducto("Telefono");
        assertEquals(false, carrito.estaVacio());
    }

    @Test
    public void testCantidadProductos() {
        carrito.agregarProducto("Telefono");
        carrito.agregarProducto("Mouse");
        carrito.agregarProducto("Teclado");
        assertEquals(3, carrito.getCantidadProductos());
    }
}
