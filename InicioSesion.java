
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * <p>JFrame para iniciar sesión con usuario y contraseña.</p>
 */
public class InicioSesion extends JFrame {
    private final List<Titulo> titulos;
    private final List<Persona> personas;
    private final List<Titulo> favoritos;
    
    /**
     * Construye la ventana de login.
     *
     * @param titulos   lista de títulos disponibles
     * @param personas  lista de personas disponibles
     * @param favoritos lista de favoritos (en memoria)
     */

    public InicioSesion(List<Titulo> titulos, List<Persona> personas, List<Titulo> favoritos) {
        this.titulos = titulos;
        this.personas = personas;
        this.favoritos = favoritos;

        setTitle("Iniciar sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360, 220);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel lblUser = new JLabel("Usuario:");
        JLabel lblPass = new JLabel("Contraseña:");
        JTextField tfUser = new JTextField(16);
        JPasswordField pfPass = new JPasswordField(16);
        BotonPersonalizado btnInicio = new BotonPersonalizado("Entrar");

        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.gridx = 0; gbc.gridy = 0; panel.add(lblUser, gbc);
        gbc.gridx = 1; panel.add(tfUser, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(lblPass, gbc);
        gbc.gridx = 1; panel.add(pfPass, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(btnInicio, gbc);

        btnInicio.addActionListener((ActionEvent e) -> {
            String user = tfUser.getText().trim();
            String pass = new String(pfPass.getPassword());
            
            if ("Aura".equals(user) && "1234".equals(pass)) {
                Menu menu = new Menu(titulos, personas, favoritos);
                menu.setVisible(true);
                this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(panel);
    }
}
