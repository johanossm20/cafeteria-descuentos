package cafeteria.descuento;

// Cada regla de descuento implementa esta interfaz.
// Para agregar una regla nueva se crea otra clase, sin tocar las que ya existen (abierto/cerrado).
public interface ReglaDescuento {

    // devuelve el total después de aplicar la regla
    double aplicar(double total);

    // descripción de la regla para mostrarla en la ventana
    String getDescripcion();
}
