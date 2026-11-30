package retrogamingmanager;

/**
 *
 * @author emmanuel
 */
public class ClienteFrecuente extends Clientes {
    public ClienteFrecuente(String DNI, String nombre, String apellidos, String telefono, String correo) {
        super(DNI, nombre, apellidos, telefono, correo, "Coleccionista Frecuente");
    }

    @Override
    public double calcularDescuento() {
        return 0.1;
    }
}
