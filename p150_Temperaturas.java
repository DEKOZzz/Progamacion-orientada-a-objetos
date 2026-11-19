import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class p150_Temperaturas extends JFrame implements ActionListener {
    private JLabel lblFahrenheit, lblCentigrados;
    private JTextField txtFahrenheit, txtCentigrados;
    private JRadioButton rbtCentigrados, rbtFahrenheit;
    private ButtonGroup grupoOpciones;
    private JButton btnCalcular, btnSalir;

    public p150_Temperaturas() {
        super("Convertir Temperaturas");
        setLayout(null);

        // Etiquetas
        lblFahrenheit = new JLabel("Fahrenheit:", SwingConstants.RIGHT);
        lblFahrenheit.setBounds(30, 20, 120, 25);
        add(lblFahrenheit);

        lblCentigrados = new JLabel("Centígrados:", SwingConstants.RIGHT);
        lblCentigrados.setBounds(30, 55, 120, 25);
        add(lblCentigrados);

        // Campos de texto
        txtFahrenheit = new JTextField();
        txtFahrenheit.setBounds(160, 20, 160, 25);
        add(txtFahrenheit);

        txtCentigrados = new JTextField();
        txtCentigrados.setBounds(160, 55, 160, 25);
        txtCentigrados.setEditable(false); // Inicia deshabilitado porque la primera opción calcula Centígrados
        add(txtCentigrados);

        // Botones de radio
        rbtCentigrados = new JRadioButton("Calcular Centígrados", true);
        rbtCentigrados.setBounds(20, 95, 165, 25);
        rbtCentigrados.addActionListener(this);
        add(rbtCentigrados);

        rbtFahrenheit = new JRadioButton("Calcular Fahrenheit", false);
        rbtFahrenheit.setBounds(190, 95, 165, 25);
        rbtFahrenheit.addActionListener(this);
        add(rbtFahrenheit);

        grupoOpciones = new ButtonGroup();
        grupoOpciones.add(rbtCentigrados);
        grupoOpciones.add(rbtFahrenheit);

        // Botones de acción
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(80, 135, 100, 30);
        btnCalcular.addActionListener(this);
        add(btnCalcular);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(190, 135, 100, 30);
        btnSalir.addActionListener(this);
        add(btnSalir);

        // Configuración de ventana
        setSize(380, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Alternar edición de campos según el radio button seleccionado
        if (e.getSource() == rbtCentigrados) {
            txtFahrenheit.setEditable(true);
            txtCentigrados.setEditable(false);
            txtFahrenheit.setText("");
            txtCentigrados.setText("");
            txtFahrenheit.requestFocus();
        } else if (e.getSource() == rbtFahrenheit) {
            txtFahrenheit.setEditable(false);
            txtCentigrados.setEditable(true);
            txtFahrenheit.setText("");
            txtCentigrados.setText("");
            txtCentigrados.requestFocus();
        } else if (e.getSource() == btnCalcular) {
            try {
                if (rbtCentigrados.isSelected()) {
                    double f = Double.parseDouble(txtFahrenheit.getText());
                    double c = (f - 32.0) * 5.0 / 9.0;
                    txtCentigrados.setText(String.format("%.2f", c));
                } else {
                    double c = Double.parseDouble(txtCentigrados.getText());
                    double f = (c * 9.0 / 5.0) + 32.0;
                    txtFahrenheit.setText(String.format("%.2f", f));
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor ingrese una temperatura válida.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == btnSalir) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new p150_Temperaturas().setVisible(true);
        });
    }
}