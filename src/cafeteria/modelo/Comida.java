package cafeteria.modelo;

// Comida: hereda de Producto
public class Comida extends Producto {

    private final boolean caliente;

    public Comida(String nombre, double precio, boolean caliente) {
        super(nombre, precio);
        this.caliente = caliente;
    }

    public boolean isCaliente() {
        return caliente;
    }

    @Override
    public String getCategoria() {
        return caliente ? "Comida caliente" : "Comida fría";
    }
}
