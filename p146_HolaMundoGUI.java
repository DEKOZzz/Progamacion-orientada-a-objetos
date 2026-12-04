import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class p146_HolaMundoGUI extends JFrame {
    public p146_HolaMundoGUI() {
        super("Hola Mundo");
        setLayout(new FlowLayout());
        JLabel mensaje = new JLabel("Hola Mundo.", JLabel.CENTER);
        mensaje.setFont(new Font("Times New Roman", Font.BOLD, 30));
        add(mensaje);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new p146_HolaMundoGUI().setVisible(true));
    }
}
