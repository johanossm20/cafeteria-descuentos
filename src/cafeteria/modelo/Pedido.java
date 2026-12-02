package cafeteria.modelo;

import java.util.ArrayList;
import java.util.List;

// Pedido: guarda los productos y suma el total (sin descuento)
public class Pedido {

    private final List<Producto> productos = new ArrayList<>();

    public void agregar(Producto producto) {
        productos.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public List<Producto> getProductos() {
        return productos;
    }
}
