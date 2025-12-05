
/**
 * <p>Clase que representa un actor.</p>
 */
public class Actor extends Persona {
    private String nacionalidad;

    public Actor(int id, String nombre, int edad, String nacionalidad, String rutaImagen) {
        super(id, nombre, edad, rutaImagen);
        this.nacionalidad = nacionalidad;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Nacionalidad: " + nacionalidad);
    }

    public String getNacionalidad() {
        return nacionalidad;
    }
}

