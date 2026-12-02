package cafeteria.vista;

import cafeteria.descuento.DescuentoPorMonto;
import cafeteria.descuento.ReglaDescuento;
import cafeteria.persistencia.ConexionBD;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.Locale;

// Ventana principal (Swing). Solo muestra datos y maneja eventos;
// el descuento y la conexión están en otras clases.
public class VentanaPrincipal extends JFrame {

    private final JTextField campoMonto = new JTextField(10);
    private final JButton botonCalcular = new JButton("Calcular Descuento");
    private final JTextArea areaResultado = new JTextArea(12, 40);

    private final ReglaDescuento regla = new DescuentoPorMonto();
    private final ConexionBD conexionBD = new ConexionBD();

    public VentanaPrincipal() {
        super("Cafetería - Descuentos de pedidos");
        armarInterfaz();
        configurarEventos();
        probarConexionAlIniciar();
    }

    private void armarInterfaz() {
        JPanel panelEntrada = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelEntrada.add(new JLabel("Total del pedido ($):"));
        panelEntrada.add(campoMonto);
        panelEntrada.add(botonCalcular);

        areaResultado.setEditable(false);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);

        JPanel panelPrincipal = new JPanel(new BorderLayout(5, 5));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelPrincipal.add(panelEntrada, BorderLayout.NORTH);
        panelPrincipal.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        setContentPane(panelPrincipal);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void configurarEventos() {
        // al presionar el botón: lee el monto, aplica la lambda y muestra el resultado
        botonCalcular.addActionListener(e -> calcularDescuento());
        campoMonto.addActionListener(e -> calcularDescuento()); // también con Enter
    }

    private void calcularDescuento() {
        String texto = campoMonto.getText().trim().replace(',', '.');
        try {
            double total = Double.parseDouble(texto);
            if (total < 0) {
                mostrar("[ERROR] El monto no puede ser negativo.");
                return;
            }
            double totalFinal = regla.aplicar(total);
            double ahorro = total - totalFinal;

            mostrar(String.format(Locale.US,
                    "Regla aplicada: %s%n"
                    + "Total sin descuento: $%.2f%n"
                    + "Descuento:           $%.2f%n"
                    + "TOTAL A PAGAR:       $%.2f",
                    regla.getDescripcion(), total, ahorro, totalFinal));
        } catch (NumberFormatException ex) {
            mostrar("[ERROR] Ingresa un monto numérico válido, por ejemplo 12.50");
        }
    }

    private void probarConexionAlIniciar() {
        areaResultado.setText("Probando conexión a la base de datos...\n");
        areaResultado.append(conexionBD.probarConexion() + "\n");
    }

    private void mostrar(String mensaje) {
        areaResultado.append("\n" + mensaje + "\n");
    }
}
