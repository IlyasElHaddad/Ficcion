
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * <p>Ventana principal tras el login: permite elegir entre Películas y Series.</p>
 */
public class Menu extends JFrame {
    private final List<Titulo> titulos;
    private final List<Persona> personas;
    private final List<Titulo> favoritos;

    /**
     * Constructor del menú principal.
     *
     * @param titulos   lista de títulos
     * @param personas  lista de personas
     * @param favoritos lista de favoritos
     */
    public Menu(List<Titulo> titulos, List<Persona> personas, List<Titulo> favoritos) {
        this.titulos = titulos;
        this.personas = personas;
        this.favoritos = favoritos;

        setTitle("Menú principal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(480, 220);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel lbl = new JLabel("Elige una opción:");
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD, 16f));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; p.add(lbl, gbc);

        BotonPersonalizado btnPeliculas = new BotonPersonalizado("Películas");
        BotonPersonalizado btnSeries = new BotonPersonalizado("Series");
        BotonPersonalizado btnFavoritos = new BotonPersonalizado("Favoritos");

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; p.add(btnPeliculas, gbc);
        gbc.gridx = 1; p.add(btnSeries, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; p.add(btnFavoritos, gbc);

        btnPeliculas.addActionListener(e -> {
            FramePeliculas fm = new FramePeliculas(titulos, favoritos, this);
            fm.setVisible(true);
            this.dispose();
        });

        btnSeries.addActionListener(e -> {
            FrameSeries fs = new FrameSeries(titulos, favoritos, this);
            fs.setVisible(true);
            this.dispose();
        });

        btnFavoritos.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            if (favoritos.isEmpty()) sb.append("No hay favoritos guardados.");
            else {
                for (Titulo t : favoritos) {
                    sb.append(t.getNombre()).append(" (ID=").append(t.getId()).append(")\n");
                }
            }
            JOptionPane.showMessageDialog(this, sb.toString(), "Favoritos", JOptionPane.INFORMATION_MESSAGE);
        });

        add(p);
    }
}
