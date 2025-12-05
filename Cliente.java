
/**
 * <p>Clase que representa un cliente del sistema.</p>
 */

public class Cliente extends Persona {
    private TipoCliente tipoCliente;

    public Cliente(int id, String nombre, int edad, TipoCliente tipoCliente, String rutaImagen) {
        super(id, nombre, edad, rutaImagen);
        this.tipoCliente = tipoCliente;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Tipo de cliente: " + tipoCliente);
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }
}
