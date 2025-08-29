package JavaTestJunit.test.TallerTestingJava;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProductoTest {
    private Producto producto;

    @Before
    public void setUp() {
        producto = new Producto();
    }

    @Test
    public void testDescuento1() {
        double resultado = producto.calcularPrecioFinal("Cereal", 20000.0, 0);
        assertEquals(20000.0, resultado, 0.000);
    }

    @Test
    public void testDescuento2() {
        double resultado = producto.calcularPrecioFinal("Leche", 10000.0, 0.10);
        assertEquals(9000.0, resultado, 0.001);
    }

    @Test
    public void testDescuento3() {
        double resultado = producto.calcularPrecioFinal("Pan", 5000.0, 0.50);
        assertEquals(2500.0, resultado, 0.005);
    }
}
