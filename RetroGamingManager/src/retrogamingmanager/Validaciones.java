package retrogamingmanager;

/**
 *
 * @author emmanuel
 */
public class Validaciones {
    public boolean esVacio(String texto)
    {
        if (texto == null || texto.length() == 0)
        {
            return true;
        }
        return false;
    }
    public boolean tieneLongitud(String texto, int longitud) {
        return texto != null && texto.length() == longitud;
    }

    public boolean esTipoClienteValido(String texto)
    {
        if (texto == null)
            return false;
        if (texto.equals("Regular") || texto.equals("Coleccionista Frecuente"))
            return true;
        return false;
    }

    public boolean esRolValido(String texto)
    {
        if (texto == null)
            return false;
        if (texto.equals("Administrador") || texto.equals("Vendedor") || texto.equals("Almacenero"))
            return true;
        return false;
    }




    public String validarObligatorio(String texto, String Campo)
    {
        if (esVacio(texto))
            return "El campo " + Campo + " es obligatorio";
        return null;
    }

    public String validarDNI(String texto)
    {
        String obl = validarObligatorio(texto, "DNI");
        if (obl != null)
            return obl;
        if (!tieneLongitud(texto, 8))
            return "El DNI debe tener 8 dígitos";
        return null;
    }


    public String validarTelefono(String texto)
    {
        String obl = validarObligatorio(texto, "Telefono");
        if (obl != null)
            return obl;
        if (!tieneLongitud(texto, 9))
            return "El teléfono debe tener 9 dígitos";
        return null;
    }

    public String validarCorreo(String texto)
    {

        String obl = validarObligatorio(texto, "Correo");
        if (obl != null)
            return obl;
        return null;
    }

    public String validarDatosCliente(String DNI, String nombres, String apellidos, String telefono, String correo)
    {
        String[] miarray = new String[5];
        miarray[0] = validarDNI(DNI);
        miarray[1] = validarObligatorio(nombres, "nombre");
        miarray[2] = validarObligatorio(apellidos, "apellidos");
        miarray[3] = validarTelefono(telefono);
        miarray[4] = validarCorreo(correo);
        for (int a = 0; miarray.length > a ; a ++)
        {
            if (miarray[a] != null)
            {
                return miarray[a];
            }
        }
        return null;
    }

    public String validarDatosEmpleado(String DNI, String nombres, String apellidos, String usuario, String password, String rol)
    {

        String[] miarray = new String[6];
        miarray[0] = validarDNI(DNI);
        miarray[1] = validarObligatorio(nombres, "nombre");
        miarray[2] = validarObligatorio(apellidos, "apellidos");
        miarray[3] = validarObligatorio(usuario, "usuario");
        miarray[4] = validarObligatorio(password, "contraseña");
        miarray[5] = null;
        if (!esRolValido(rol))
        {
            miarray[5] = "El rol debe ser Administrador, Vendedor o Almacenero";
        }
        for (int a = 0; miarray.length > a ; a ++)
        {
            if (miarray[a] != null)
            {
                return miarray[a];
            }
        }
        return null;
    }

}
