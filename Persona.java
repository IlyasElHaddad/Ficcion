

/**
 * <p>Clase base que representa a una persona genérica.</p>
 */
public class Persona implements Identificable {
    private int id;
    private String nombre;
    private int edad;
    private String rutaImagen;

    public Persona(int id, String nombre, int edad, String rutaImagen) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.rutaImagen = rutaImagen;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void mostrar() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Ruta imagen: " + rutaImagen);
    }

    @Override
    public String toString() {
        return nombre + " (id=" + id + ")";
    }
}

