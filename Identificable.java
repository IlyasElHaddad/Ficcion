

/**
 * <p>Interfaz que obliga a exponer el identificador de un objeto.</p>
 */
public interface Identificable {
    int getId();
    default void mostrarId() {
        System.out.println("ID: " + getId());
    }
}


