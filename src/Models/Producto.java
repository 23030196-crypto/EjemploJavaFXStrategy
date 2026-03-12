package Models;
import Strategy.*;

public class Producto {
    private String nombre;
    private double precioBase;
    private DescuentoStrategy estrategiaDescuento;

    public Producto() {
        this.estrategiaDescuento = new SinDescuento(); // Estrategia por defecto
    }

    public void configurarProducto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public void setEstrategiaDescuento(DescuentoStrategy estrategiaDescuento) {
        this.estrategiaDescuento = estrategiaDescuento;
    }

    public double calcularPrecioFinal() {
        return estrategiaDescuento.aplicarDescuento(precioBase);
    }

    public String getNombreProducto() {
        return nombre;
    }


    public double getPrecioFinal() {
        return estrategiaDescuento.aplicarDescuento(precioBase);
    }
    public void setEstrategia(DescuentoStrategy estrategia) {
        this.estrategiaDescuento = estrategia;
    }
    public double getPrecioBase() {
        return precioBase;
    }
}