import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class p148_LeyDeNewtonGUI extends JFrame implements ActionListener {
    private static final int CALCULAR_MASA = 1;
    private static final int CALCULAR_ACELERACION = 2;
    private static final int CALCULAR_FUERZA = 3;

    private final JRadioButton rbtFuerza = new JRadioButton("Calcular fuerza", true);
    private final JRadioButton rbtMasa = new JRadioButton("Calcular masa");
    private final JRadioButton rbtAceleracion = new JRadioButton("Calcular aceleración");
    private final JTextField txtFuerza = new JTextField(12);
    private final JTextField txtMasa = new JTextField(12);
    private final JTextField txtAceleracion = new JTextField(12);
    private final JButton btnCalcular = new JButton("Calcular");
    private final JButton btnSalir = new JButton("Salir");

    public p148_LeyDeNewtonGUI() {
        super("Segunda Ley de Newton");
        setLayout(new BorderLayout(10, 10));

        ButtonGroup grupoMagnitudes = new ButtonGroup();
        grupoMagnitudes.add(rbtFuerza);
        grupoMagnitudes.add(rbtMasa);
        grupoMagnitudes.add(rbtAceleracion);

        JPanel panelRadios = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        panelRadios.add(rbtFuerza);
        panelRadios.add(rbtMasa);
        panelRadios.add(rbtAceleracion);

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 8, 8));
        panelCampos.add(new JLabel("Fuerza (N):"));
        panelCampos.add(txtFuerza);
        panelCampos.add(new JLabel("Masa (kg):"));
        panelCampos.add(txtMasa);
        panelCampos.add(new JLabel("Aceleración (m/s²):"));
        panelCampos.add(txtAceleracion);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        panelBotones.add(btnCalcular);
        panelBotones.add(btnSalir);

        rbtFuerza.addActionListener(this);
        rbtMasa.addActionListener(this);
        rbtAceleracion.addActionListener(this);
        btnCalcular.addActionListener(this);
        btnSalir.addActionListener(this);

        JPanel contenido = new JPanel(new BorderLayout(10, 10));
        contenido.setBorder(new EmptyBorder(12, 12, 12, 12));
        contenido.add(panelRadios, BorderLayout.NORTH);
        contenido.add(panelCampos, BorderLayout.CENTER);
        contenido.add(panelBotones, BorderLayout.SOUTH);
        setContentPane(contenido);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        actualizarCampos();
        pack();
        setLocationRelativeTo(null);
    }

    private void actualizarCampos() {
        txtFuerza.setEditable(!rbtFuerza.isSelected());
        txtMasa.setEditable(!rbtMasa.isSelected());
        txtAceleracion.setEditable(!rbtAceleracion.isSelected());

        if (rbtFuerza.isSelected()) {
            txtFuerza.setText("");
        } else if (rbtMasa.isSelected()) {
            txtMasa.setText("");
        } else {
            txtAceleracion.setText("");
        }
    }

    private double operar(int opcion, double v1, double v2) {
        if (!Double.isFinite(v1) || !Double.isFinite(v2) || v1 < 0 || v2 < 0) {
            throw new IllegalArgumentException("Los valores deben ser números finitos no negativos.");
        }

        double resultado;
        switch (opcion) {
            case CALCULAR_MASA:
                if (v2 == 0) {
                    throw new IllegalArgumentException("La aceleración no puede ser cero al calcular la masa.");
                }
                resultado = v1 / v2;
                break;
            case CALCULAR_ACELERACION:
                if (v2 == 0) {
                    throw new IllegalArgumentException("La masa no puede ser cero al calcular la aceleración.");
                }
                resultado = v1 / v2;
                break;
            case CALCULAR_FUERZA:
                resultado = v1 * v2;
                break;
            default:
                throw new IllegalArgumentException("La magnitud seleccionada no es válida.");
        }

        if (!Double.isFinite(resultado)) {
            throw new IllegalArgumentException("El resultado está fuera del rango numérico permitido.");
        }
        return resultado;
    }

    private void calcular() {
        try {
            double resultado;
            if (rbtMasa.isSelected()) {
                double fuerza = Double.parseDouble(txtFuerza.getText().trim());
                double aceleracion = Double.parseDouble(txtAceleracion.getText().trim());
                resultado = operar(CALCULAR_MASA, fuerza, aceleracion);
                txtMasa.setText(String.format("%.2f", resultado));
            } else if (rbtAceleracion.isSelected()) {
                double fuerza = Double.parseDouble(txtFuerza.getText().trim());
                double masa = Double.parseDouble(txtMasa.getText().trim());
                resultado = operar(CALCULAR_ACELERACION, fuerza, masa);
                txtAceleracion.setText(String.format("%.2f", resultado));
            } else {
                double masa = Double.parseDouble(txtMasa.getText().trim());
                double aceleracion = Double.parseDouble(txtAceleracion.getText().trim());
                resultado = operar(CALCULAR_FUERZA, masa, aceleracion);
                txtFuerza.setText(String.format("%.2f", resultado));
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Verifica los datos ingresados. Deben ser números válidos no negativos "
                            + "y los divisores no pueden ser cero.",
                    "Datos no válidos",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == btnSalir) {
            dispose();
        } else if (origen == btnCalcular) {
            calcular();
        } else if (origen == rbtFuerza || origen == rbtMasa || origen == rbtAceleracion) {
            actualizarCampos();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new p148_LeyDeNewtonGUI().setVisible(true));
    }
}
