
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * <p>Ventana que muestra las películas disponibles y su información, incluyendo la imagen.</p>
 */
public class FramePeliculas extends JFrame {

    private final List<Titulo> titulos;
    private final List<Titulo> favoritos;
    private final JFrame parent;

    /**
     * Constructor.
     *
     * @param titulos   lista de títulos
     * @param favoritos lista de favoritos (en memoria)
     * @param parent    ventana padre para volver atrás
     */
    public FramePeliculas(List<Titulo> titulos, List<Titulo> favoritos, JFrame parent) {
        this.titulos = titulos;
        this.favoritos = favoritos;
        this.parent = parent;

        setTitle("Películas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        DefaultListModel<Pelicula> model = new DefaultListModel<>();
        for (Titulo t : titulos) {
            if (t instanceof Pelicula) model.addElement((Pelicula) t);
        }

        JList<Pelicula> list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane sp = new JScrollPane(list);

        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(300, 300));
        JTextArea info = new JTextArea(8, 30);
        info.setEditable(false);
        info.setLineWrap(true);
        info.setWrapStyleWord(true);

        BotonPersonalizado btnFavorito = new BotonPersonalizado("Agregar a favoritos");
        BotonPersonalizado btnVolver = new BotonPersonalizado("Volver");

        list.addListSelectionListener(e -> {
            Pelicula s = list.getSelectedValue();
            if (s != null) {
                info.setText("");
                info.append("Nombre: " + s.getNombre() + "\n");
                info.append("ID: " + s.getId() + "\n");
                info.append("Duración: " + s.getDuracion() + " minutos\n");
                cargarImagen(s.getRutaImagen(), imageLabel, 300, 300);
            }
        });

        btnFavorito.addActionListener(e -> {
            Pelicula s = list.getSelectedValue();
            if (s != null) {
                if (!favoritos.contains(s)) {
                    favoritos.add(s);
                    JOptionPane.showMessageDialog(this, "Añadido a favoritos: " + s.getNombre());
                } else {
                    JOptionPane.showMessageDialog(this, "Ya estaba en favoritos.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una película primero.");
            }
        });

        btnVolver.addActionListener(e -> {
            parent.setVisible(true);
            this.dispose();
        });

        JPanel right = new JPanel(new BorderLayout(6, 6));
        right.add(imageLabel, BorderLayout.NORTH);
        right.add(new JScrollPane(info), BorderLayout.CENTER);
        JPanel bottom = new JPanel();
        bottom.add(btnFavorito);
        bottom.add(btnVolver);
        right.add(bottom, BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout(8, 8));
        getContentPane().add(sp, BorderLayout.WEST);
        getContentPane().add(right, BorderLayout.CENTER);
    }

    private void cargarImagen(String ruta, JLabel label, int w, int h) {
    try {
        java.net.URL url = getClass().getResource(ruta);
        if (url == null) {
            System.err.println("ERROR: No se encontró la imagen en: " + ruta);
            label.setIcon(null);
            return;
        }
        ImageIcon icon = new ImageIcon(url);
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(img));
    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
