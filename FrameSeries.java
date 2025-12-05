
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * <p>Ventana que muestra las series disponibles y su información, incluyendo la imagen.</p>
 */
public class FrameSeries extends JFrame {

    private final List<Titulo> titulos;
    private final List<Titulo> favoritos;
    private final JFrame parent;

    /**
     * Constructor.
     *
     * @param titulos   lista de títulos (contiene series y películas)
     * @param favoritos lista de favoritos
     * @param parent    ventana padre para poder volver atrás
     */
    public FrameSeries(List<Titulo> titulos, List<Titulo> favoritos, JFrame parent) {
        this.titulos = titulos;
        this.favoritos = favoritos;
        this.parent = parent;

        setTitle("Series");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        DefaultListModel<Serie> model = new DefaultListModel<>();
        for (Titulo t : titulos) {
            if (t instanceof Serie) model.addElement((Serie) t);
        }

        JList<Serie> list = new JList<>(model);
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
            Serie s = list.getSelectedValue();
            if (s != null) {
                info.setText("");
                info.append("Nombre: " + s.getNombre() + "\n");
                info.append("ID: " + s.getId() + "\n");
                info.append("Temporadas: " + s.temporadas + "\n");
                info.append("Duración total aproximada: " + s.calcularDuracionTotal() + " minutos\n");
                cargarImagen(s.getRutaImagen(), imageLabel, 300, 300);
            }
        });

        btnFavorito.addActionListener(e -> {
            Serie s = list.getSelectedValue();
            if (s != null) {
                if (!favoritos.contains(s)) {
                    favoritos.add(s);
                    JOptionPane.showMessageDialog(this, "Añadido a favoritos: " + s.getNombre());
                } else {
                    JOptionPane.showMessageDialog(this, "Ya estaba en favoritos.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una serie primero.");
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
        ImageIcon icon = new ImageIcon(getClass().getResource(ruta));
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(img));
    } catch (Exception e) {
        System.out.println("No hay imagen");
    }
  }

}
