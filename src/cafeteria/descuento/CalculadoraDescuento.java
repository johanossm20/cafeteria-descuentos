package cafeteria.descuento;

// Interfaz funcional: tiene un solo método, por eso se puede usar con lambda
@FunctionalInterface
public interface CalculadoraDescuento {

    // recibe el total y devuelve el total ya con el descuento
    double calcular(double total);
}
