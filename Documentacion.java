

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal del programa.
 */
public class Documentacion {
    private static final List<Titulo> titulos = new ArrayList<>();
    private static final List<Persona> personas = new ArrayList<>();
    private static final List<Titulo> favoritos = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            crearObjetos();
            new InicioSesion(titulos, personas, favoritos).setVisible(true);
        });
    }

    public static void crearObjetos() {

        titulos.add(new Serie(1, "Breaking Bad", 5,
                new int[]{7, 13, 13, 13, 16},
                new int[]{45, 47, 46, 45, 50},
                "/img/serie1.png"));

        titulos.add(new Serie(2, "Sneaky Pete", 3,
                new int[]{10, 10, 10},
                new int[]{50, 50, 50},
                "/img/serie2.png"));

        titulos.add(new Pelicula(3, "El último samurái", 154, "/img/pelicula1.png"));
        titulos.add(new Pelicula(4, "Heat", 170, "/img/pelicula2.png"));

        personas.add(new Cliente(5, "Ilyas", 21, TipoCliente.PREMIUM, "/img/premium.png"));
        personas.add(new Cliente(6, "Villa", 30, TipoCliente.BASICO, "/img/basico.png"));

        personas.add(new Actor(7, "Bryan Cranston", 67, "USA", "/img/actor1.png"));
        personas.add(new Actor(8, "Keanu Reeves", 60, "Canada", "/img/actor2.png"));
    }

    public static List<Titulo> getFavoritos() { 
        return favoritos; 
    }
    public static List<Titulo> getTitulos() {
        return titulos; 
    }
    public static List<Persona> getPersonas() { 
        return personas; 
    }
}
