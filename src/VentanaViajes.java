import javax.swing.*;
import java.awt.*;

public class VentanaViajes extends JFrame {
    private static final double IVA = 0.15;
    private static final double SEGURO = 25.0;

    private final JTextField txtNombre = new JTextField();
    private final JTextField txtCedula = new JTextField();
    private final JTextField txtCorreo = new JTextField();
    private final JComboBox<Paquete> cmbPaquete = new JComboBox<>(new Paquete[]{
            new Paquete("Galápagos", 5, 850),
            new Paquete("Cartagena", 4, 620),
            new Paquete("Cancún", 6, 980),
            new Paquete("Cusco y Machu Picchu", 5, 760)
    });
    private final JSpinner spnPersonas = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
    private final JCheckBox chkSeguro = new JCheckBox("Seguro de viaje ($25 por persona)");
    private final JComboBox<String> cmbPago =
            new JComboBox<>(new String[]{"Tarjeta", "Transferencia", "Efectivo"});
    private final JLabel lblTotal = new JLabel();

    public VentanaViajes() {
        super("Compra de paquetes de viajes");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel campos = new JPanel(new GridLayout(0, 2, 10, 10));
        agregar(campos, "Nombre completo:", txtNombre);
        agregar(campos, "Cédula (10 dígitos):", txtCedula);
        agregar(campos, "Correo:", txtCorreo);
        agregar(campos, "Paquete:", cmbPaquete);
        agregar(campos, "Personas:", spnPersonas);
        agregar(campos, "Forma de pago:", cmbPago);
        campos.add(chkSeguro);
        campos.add(lblTotal);

        JButton btnComprar = new JButton("Comprar paquete");
        JButton btnLimpiar = new JButton("Limpiar");
        btnComprar.addActionListener(e -> comprar());
        btnLimpiar.addActionListener(e -> limpiar());
        cmbPaquete.addActionListener(e -> actualizarTotal());
        spnPersonas.addChangeListener(e -> actualizarTotal());
        chkSeguro.addActionListener(e -> actualizarTotal());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnLimpiar);
        botones.add(btnComprar);

        JPanel raiz = new JPanel(new BorderLayout(0, 15));
        raiz.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        raiz.add(campos, BorderLayout.CENTER);
        raiz.add(botones, BorderLayout.SOUTH);
        setContentPane(raiz);

        actualizarTotal();
        pack();
        setLocationRelativeTo(null);
    }

    private void agregar(JPanel panel, String texto, JComponent campo) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setLabelFor(campo);
        panel.add(etiqueta);
        panel.add(campo);
    }

    private double calcularTotal() {
        Paquete p = (Paquete) cmbPaquete.getSelectedItem();
        int personas = (int) spnPersonas.getValue();
        double subtotal = p.precio * personas;
        if (chkSeguro.isSelected()) subtotal += SEGURO * personas;
        return subtotal * (1 + IVA);
    }

    private void actualizarTotal() {
        lblTotal.setText(String.format("Total con IVA: $%.2f", calcularTotal()));
    }

    private void comprar() {
        String nombre = txtNombre.getText().trim();
        String cedula = txtCedula.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (nombre.isEmpty()) { error("Ingrese su nombre.", txtNombre); return; }
        if (!cedula.matches("\\d{10}")) { error("La cédula debe tener 10 dígitos.", txtCedula); return; }
        if (!correo.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) { error("Ingrese un correo válido.", txtCorreo); return; }

        String resumen = String.format(
                "Cliente: %s%nCédula: %s%nCorreo: %s%nPaquete: %s%nPersonas: %d%nSeguro: %s%nPago: %s%nTotal: $%.2f",
                nombre, cedula, correo, cmbPaquete.getSelectedItem(), (int) spnPersonas.getValue(),
                chkSeguro.isSelected() ? "Sí" : "No", cmbPago.getSelectedItem(), calcularTotal());

        int r = JOptionPane.showConfirmDialog(this, resumen, "¿Confirmar compra?", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Compra registrada.\n\n" + resumen);
            limpiar();
        }
    }

    private void error(String mensaje, JComponent campo) {
        JOptionPane.showMessageDialog(this, mensaje, "Revise los datos", JOptionPane.WARNING_MESSAGE);
        campo.requestFocusInWindow();
    }

    private void limpiar() {
        txtNombre.setText("");
        txtCedula.setText("");
        txtCorreo.setText("");
        cmbPaquete.setSelectedIndex(0);
        spnPersonas.setValue(1);
        chkSeguro.setSelected(false);
        cmbPago.setSelectedIndex(0);
        actualizarTotal();
    }
}
