package cafeteria;

import cafeteria.vista.VentanaPrincipal;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        // Swing se inicia en el hilo de eventos
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
