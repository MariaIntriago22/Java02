import java.awt.*;
import javax.swing.*;

class Producto {
    private String nombre;
    private double precioUnitario;

    public Producto(String nombre, double precioUnitario) {
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
    }

    // Método con retorno: raíz cuadrada
    public double calcularRaizCuadrada(double valor) {
        return Math.sqrt(valor);
    }

    // Método con retorno: raíz cúbica
    public double calcularRaizCubica(double valor) {
        return Math.cbrt(valor);
    }

    // Método void: potencia
    public void mostrarPotencia(double base, double exponente) {
        double resultado = Math.pow(base, exponente);
        System.out.println("Producto: " + nombre + " | Potencia (" + base + "^" + exponente + ") = " + resultado);
    }

    // Método con retorno: subtotal de venta
    public double calcularSubtotal(int cantidad) {
        return precioUnitario * cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return String.format("%s - $%.2f", nombre, precioUnitario);
    }
}

public class TiendaMascotas extends JFrame {
    private final JComboBox<Producto> cmbProducto = new JComboBox<>(new Producto[]{
            new Producto("Alimento para perro", 18.50),
            new Producto("Alimento para gato", 15.00),
            new Producto("Collar", 6.75),
            new Producto("Juguete", 4.25)
    });
    private final JSpinner spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
    private final JTextArea txtDetalle = new JTextArea(12, 35);
    private double total = 0;

    public TiendaMascotas() {
        super("Tienda de mascotas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 10, 10));
        formulario.add(new JLabel("Producto:"));
        formulario.add(cmbProducto);
        formulario.add(new JLabel("Cantidad:"));
        formulario.add(spnCantidad);

        JButton btnAgregar = new JButton("Agregar a la compra");
        JButton btnNueva = new JButton("Nueva compra");
        btnAgregar.addActionListener(e -> agregar());
        btnNueva.addActionListener(e -> {
            total = 0;
            txtDetalle.setText("");
        });
        formulario.add(btnAgregar);
        formulario.add(btnNueva);

        txtDetalle.setEditable(false);
        JPanel raiz = new JPanel(new BorderLayout(0, 12));
        raiz.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        raiz.add(formulario, BorderLayout.NORTH);
        raiz.add(new JScrollPane(txtDetalle), BorderLayout.CENTER);
        setContentPane(raiz);
        pack();
        setLocationRelativeTo(null);
    }

    private void agregar() {
        Producto p = (Producto) cmbProducto.getSelectedItem();
        int cantidad = (int) spnCantidad.getValue();
        double subtotal = p.calcularSubtotal(cantidad);
        total += subtotal;

        txtDetalle.append(String.format(
                "%s x %d = $%.2f%n  Raíz cuadrada: %.2f | Raíz cúbica: %.2f%n  Cantidad al cuadrado: %.0f%nTotal: $%.2f%n%n",
                p.getNombre(), cantidad, subtotal,
                p.calcularRaizCuadrada(subtotal), p.calcularRaizCubica(subtotal),
                Math.pow(cantidad, 2), total));
        p.mostrarPotencia(cantidad, 2); // se muestra en la consola
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TiendaMascotas().setVisible(true));
    }
}
