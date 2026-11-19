import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class p149_PagaTrabjador extends JFrame implements ActionListener {
    private JLabel lblHoras, lblPagaHora, lblTasa, lblPagaBruta, lblImpuesto, lblPagaNeta;
    private JTextField txtHoras, txtPagaHora, txtTasa, txtPagaBruta, txtImpuesto, txtPagaNeta;
    private JButton btnCalcular, btnSalir;

    public p149_PagaTrabjador() {
        super("Calcular Paga de Trabajador");
        setLayout(null);

        // Etiquetas alineadas a la derecha
        lblHoras = new JLabel("Horas Trabajadas:", SwingConstants.RIGHT);
        lblHoras.setBounds(20, 20, 160, 25);
        add(lblHoras);

        lblPagaHora = new JLabel("Paga por Hora:", SwingConstants.RIGHT);
        lblPagaHora.setBounds(20, 55, 160, 25);
        add(lblPagaHora);

        lblTasa = new JLabel("Tasa de Impuestos (%):", SwingConstants.RIGHT);
        lblTasa.setBounds(20, 90, 160, 25);
        add(lblTasa);

        lblPagaBruta = new JLabel("Paga Bruta:", SwingConstants.RIGHT);
        lblPagaBruta.setBounds(20, 125, 160, 25);
        add(lblPagaBruta);

        lblImpuesto = new JLabel("Impuesto:", SwingConstants.RIGHT);
        lblImpuesto.setBounds(20, 160, 160, 25);
        add(lblImpuesto);

        lblPagaNeta = new JLabel("Paga Neta:", SwingConstants.RIGHT);
        lblPagaNeta.setBounds(20, 195, 160, 25);
        add(lblPagaNeta);

        // Campos de texto de entrada
        txtHoras = new JTextField();
        txtHoras.setBounds(190, 20, 150, 25);
        add(txtHoras);

        txtPagaHora = new JTextField();
        txtPagaHora.setBounds(190, 55, 150, 25);
        add(txtPagaHora);

        txtTasa = new JTextField();
        txtTasa.setBounds(190, 90, 150, 25);
        add(txtTasa);

        // Campos de texto de salida (no editables)
        txtPagaBruta = new JTextField();
        txtPagaBruta.setBounds(190, 125, 150, 25);
        txtPagaBruta.setEditable(false);
        add(txtPagaBruta);

        txtImpuesto = new JTextField();
        txtImpuesto.setBounds(190, 160, 150, 25);
        txtImpuesto.setEditable(false);
        add(txtImpuesto);

        txtPagaNeta = new JTextField();
        txtPagaNeta.setBounds(190, 195, 150, 25);
        txtPagaNeta.setEditable(false);
        add(txtPagaNeta);

        // Botones
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(85, 240, 100, 30);
        btnCalcular.addActionListener(this);
        add(btnCalcular);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(195, 240, 100, 30);
        btnSalir.addActionListener(this);
        add(btnSalir);

        // Configuración de ventana
        setSize(380, 325);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            try {
                double horas = Double.parseDouble(txtHoras.getText());
                double pagaHora = Double.parseDouble(txtPagaHora.getText());
                double tasa = Double.parseDouble(txtTasa.getText());

                double pagaBruta = horas * pagaHora;
                double impuesto = pagaBruta * (tasa / 100.0);
                double pagaNeta = pagaBruta - impuesto;

                txtPagaBruta.setText(String.format("%.2f", pagaBruta));
                txtImpuesto.setText(String.format("%.2f", impuesto));
                txtPagaNeta.setText(String.format("%.2f", pagaNeta));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor ingrese valores numéricos válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == btnSalir) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new p149_PagaTrabjador().setVisible(true);
        });
    }
}