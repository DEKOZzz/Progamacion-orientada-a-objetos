import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class p147_AreaTrianguloGUI extends JFrame implements ActionListener {
    private final JTextField txtBase = new JTextField(12);
    private final JTextField txtAltura = new JTextField(12);
    private final JLabel lblResultado = new JLabel(" ");
    private final JButton btnCalcular = new JButton("Calcular");
    private final JButton btnSalir = new JButton("Salir");

    public p147_AreaTrianguloGUI() {
        super("Área de un triángulo");
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 8, 8));
        panelCampos.add(new JLabel("Base:"));
        panelCampos.add(txtBase);
        panelCampos.add(new JLabel("Altura:"));
        panelCampos.add(txtAltura);
        panelCampos.add(new JLabel("Área:"));
        panelCampos.add(lblResultado);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        panelBotones.add(btnCalcular);
        panelBotones.add(btnSalir);

        btnCalcular.addActionListener(this);
        btnSalir.addActionListener(this);

        JPanel contenido = new JPanel(new BorderLayout(10, 10));
        contenido.setBorder(new EmptyBorder(12, 12, 12, 12));
        contenido.add(panelCampos, BorderLayout.CENTER);
        contenido.add(panelBotones, BorderLayout.SOUTH);
        setContentPane(contenido);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSalir) {
            dispose();
        } else if (e.getSource() == btnCalcular) {
            calcular();
        }
    }

    private void calcular() {
        try {
            double base = Double.parseDouble(txtBase.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());
            if (!Double.isFinite(base) || !Double.isFinite(altura)
                    || base <= 0 || altura <= 0) {
                throw new IllegalArgumentException("La base y la altura deben ser positivas.");
            }

            double area = base * altura / 2;
            lblResultado.setText(String.format("%.2f", area));
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingresa valores numéricos positivos para la base y la altura.",
                    "Datos no válidos",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new p147_AreaTrianguloGUI().setVisible(true));
    }
}
