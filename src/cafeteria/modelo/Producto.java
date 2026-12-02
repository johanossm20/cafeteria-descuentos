package cafeteria.modelo;

// Clase base. Es abstracta porque en la cafetería siempre se vende una bebida o una comida.
public abstract class Producto {

    private final String nombre;
    private final double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // cada hija lo implementa a su manera
    public abstract String getCategoria();

    @Override
    public String toString() {
        return getCategoria() + ": " + nombre + " ($" + precio + ")";
    }
}
