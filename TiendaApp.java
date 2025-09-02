import javax.swing.*;
import java.awt.*;

public class TiendaApp extends JFrame {
    private Tienda tienda;
    private JTextArea output;

    public TiendaApp() {
        tienda = new Tienda();
        tienda.agregarProducto(new Producto("Lapiz", "papeleria", 50, 10, 10));
        tienda.agregarProducto(new Producto("Leche", "supermercado", 30, 5, 50));
        tienda.agregarProducto(new Producto("Aspirina", "drogueria", 20, 5, 100));

        setTitle("Sistema de Tienda");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        output = new JTextArea();
        add(new JScrollPane(output), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        JButton btnVender = new JButton("Vender");
        btnVender.addActionListener(e -> venderProducto());
        panelBotones.add(btnVender);

        JButton btnPedido = new JButton("Hacer Pedido");
        btnPedido.addActionListener(e -> hacerPedido());
        panelBotones.add(btnPedido);

        JButton btnStats = new JButton("Estadísticas");
        btnStats.addActionListener(e -> mostrarEstadisticas());
        panelBotones.add(btnStats);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void venderProducto() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del producto:");
        int unidades = Integer.parseInt(JOptionPane.showInputDialog(this, "Cantidad a vender:"));
        if (tienda.venderProducto(nombre, unidades)) {
            output.append("Venta realizada: " + unidades + " de " + nombre + "\n");
        } else {
            output.append("No se pudo realizar la venta.\n");
        }
    }

    private void hacerPedido() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del producto:");
        int unidades = Integer.parseInt(JOptionPane.showInputDialog(this, "Cantidad a pedir:"));
        tienda.hacerPedido(nombre, unidades);
        output.append("Pedido realizado de " + unidades + " unidades de " + nombre + "\n");
    }

    private void mostrarEstadisticas() {
        Producto mas = tienda.masVendido();
        Producto menos = tienda.menosVendido();

        output.append("📊 Estadísticas:\n");
        output.append("Más vendido: " + (mas != null ? mas.getNombre() : "Ninguno") + "\n");
        output.append("Menos vendido: " + (menos != null ? menos.getNombre() : "Ninguno") + "\n");
        output.append("Total ventas: $" + tienda.getDineroTotal() + "\n");
        output.append("Promedio por unidad: $" + tienda.promedioVentas() + "\n\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TiendaApp().setVisible(true));
    }
}