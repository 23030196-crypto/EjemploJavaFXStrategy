package Strategy;

public interface DescuentoStrategy {
    double aplicarDescuento(double precioOriginal);
}

/*class DescuentoFijo implements DescuentoStrategy {
    private double montoDescuento;

    public DescuentoFijo(double montoDescuento) {
        this.montoDescuento = montoDescuento;
    }

    @Override
    public double aplicarDescuento(double precioOriginal) {
        return Math.max(0, precioOriginal - montoDescuento);
    }
}

class DescuentoPorcentaje implements DescuentoStrategy {
    private double porcentaje;

    public DescuentoPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento(double precioOriginal) {
        double descuento = precioOriginal * (porcentaje / 100);
        return precioOriginal - descuento;
    }
}

class DescuentoTemporada implements DescuentoStrategy {
    private double porcentajeBase;

    public DescuentoTemporada() {
        this.porcentajeBase = 15.0;
    }

    @Override
    public double aplicarDescuento(double precioOriginal) {
        double descuento = precioOriginal * (porcentajeBase / 100);
        return precioOriginal - descuento;
    }
}

class SinDescuento implements DescuentoStrategy {
    @Override
    public double aplicarDescuento(double precioOriginal) {
        return precioOriginal;
    }
}*/