
import javax.swing.*;
import java.awt.*;

/**
 * <p>Botón personalizado que hereda de {@link JButton} y que viene con colores por defecto.</p>
 */
public class BotonPersonalizado extends JButton {
    /**
     * Crea un botón con texto y estilo por defecto.
     *
     * @param text texto del botón
     */
    public BotonPersonalizado(String text) {
        super(text);
        setFont(getFont().deriveFont(Font.BOLD));
        setBackground(new Color(30, 144, 255));
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(true);
        setPreferredSize(new Dimension(140, 32));
    }
}

