

/**
 * <p>Clase base que representa un título de contenido audiovisual.</p>
 *
 * <p>Contiene atributos básicos como id, nombre y ruta de imagen.</p>
 */
public class Titulo implements Identificable {
    private int id;
    private String nombre;
    private String rutaImagen;

    public Titulo(int id, String nombre, String rutaImagen) {
    this.id = id;
    this.nombre = nombre;
    this.rutaImagen = rutaImagen;
}

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void mostrar() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Ruta imagen: " + rutaImagen);
    }

    @Override
    public String toString() {
        return nombre + " (id=" + id + ")";
    }
}
