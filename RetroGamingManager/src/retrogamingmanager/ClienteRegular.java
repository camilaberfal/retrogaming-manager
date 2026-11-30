package retrogamingmanager;

/**
 *
 * @author emmanuel
 */
public class ClienteRegular extends Clientes {
    public ClienteRegular(String DNI, String nombre, String apellidos, String telefono, String correo) {
        super(DNI, nombre, apellidos, telefono, correo, "Regular");
    }

    @Override
    public double calcularDescuento() { 
        return 0;
    }
     
}
