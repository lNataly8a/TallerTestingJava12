package JavaTestJunit.test.TallerTestingJava;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class InventarioTest {
    private Inventario inventario;

    @Before
    public void setUp() {
        inventario = new Inventario();
    }

    @Test
    public void testAumentarStock() {
        inventario.agregarStock(3);
        assertEquals(3, inventario.getStock());
    }

    @Test
    public void testReducirStock() {
        inventario.agregarStock(5);
        inventario.reducirStock(4);
        assertEquals(1, inventario.getStock());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReducirStockInvalido() {
        inventario.agregarStock(2);
        inventario.reducirStock(4);
    }
}
