

/**
 * <p>Clase que representa una película.</p>
 */
public class Pelicula extends Titulo {
    private int duracion;

    public Pelicula(int id, String nombre, int duracion, String rutaImagen) {
        super(id, nombre, rutaImagen);
        this.duracion = duracion;
    }

    public int getDuracion() {
        return duracion;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Duración: " + duracion + " minutos");
    }
}
