package JavaTestJunit.test.TallerTestingJava;

public class Producto {
    public String nombre;
    public double precioBase;
    public double descuento;

    public double calcularPrecioFinal(String nombre, double precio, double descuento) {
        double precioFinal = precio * descuento;
        return precio - precioFinal;
    }
}
