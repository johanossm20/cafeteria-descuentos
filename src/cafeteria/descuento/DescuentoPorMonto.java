package cafeteria.descuento;

// Descuento por monto: si el total es mayor a 10 se descuenta el 15 %, si no, nada.
// El cálculo se hace con una lambda de la interfaz CalculadoraDescuento.
public class DescuentoPorMonto implements ReglaDescuento {

    public static final double MONTO_MINIMO = 10.0;
    public static final double PORCENTAJE = 0.15;

    // la lambda del descuento
    private final CalculadoraDescuento calculadora =
            total -> total > MONTO_MINIMO ? total - (total * PORCENTAJE) : total;

    @Override
    public double aplicar(double total) {
        return calculadora.calcular(total);
    }

    @Override
    public String getDescripcion() {
        return "15 % de descuento si el total es mayor a $10";
    }
}
