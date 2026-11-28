/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package retrogamingmanager;


public class GestionPaquetes {
    
    private PaquetePromocional[] paquetes;
    private int contador;
    private String mensaje;
    private GestionJuguetes gestionJuguetes;
    private GestionServicios gestionServicios;

    public GestionPaquetes(GestionJuguetes gestionJuguetes, GestionServicios gestionServicios) {
        paquetes = new PaquetePromocional[100];
        contador = 0;
        mensaje = "";
        this.gestionJuguetes = gestionJuguetes;
        this.gestionServicios = gestionServicios;
    }

    public int getContador() {
        return contador;
    }

    public String getMensaje() {
        return mensaje;
    }

    public PaquetePromocional getPaquete(int posicion) {
        if (posicion >= 0 && posicion < contador) {
            return paquetes[posicion];
        }
        return null;
    }

    
    public PaquetePromocional buscar(String nombre) {

        if (nombre == null) {
            return null;
        }

        for (int i = 0; i < contador; i++) {
            if (paquetes[i].getNombre().equalsIgnoreCase(nombre)) {
                return paquetes[i];
            }
        }

        return null;
    }

    
    public void registrar(PaquetePromocional p) {

        if (validarDatos(p) == false) {
            return;
        }

        if (contador == paquetes.length) {
            mensaje = "No hay espacio para más paquetes.";
            return;
        }

        if (buscar(p.getNombre()) != null) {
            mensaje = "Ya existe un paquete con ese nombre.";
            return;
        }

        paquetes[contador] = p;
        contador++;

        mensaje = "Paquete registrado correctamente.";
    }

    
    public void modificar(String nombreOriginal, PaquetePromocional nuevo) {

        for (int i = 0; i < contador; i++) {

            if (paquetes[i].getNombre().equalsIgnoreCase(nombreOriginal)) {

                if (validarDatos(nuevo) == false) {
                    return;
                }

                PaquetePromocional encontrado = buscar(nuevo.getNombre());

                if (encontrado != null && encontrado != paquetes[i]) {
                    mensaje = "El nombre ya está registrado.";
                    return;
                }

                paquetes[i] = nuevo;

                mensaje = "Paquete modificado correctamente.";
                return;
            }
        }

        mensaje = "No se encontró el paquete.";
    }

    
    public void eliminar(String nombre) {

        for (int i = 0; i < contador; i++) {

            if (paquetes[i].getNombre().equalsIgnoreCase(nombre)) {

                for (int j = i; j < contador - 1; j++) {
                    paquetes[j] = paquetes[j + 1];
                }

                paquetes[contador - 1] = null;
                contador--;

                mensaje = "Paquete eliminado correctamente.";
                return;
            }
        }

        mensaje = "No se encontró el paquete.";
    }

    
    private boolean validarDatos(PaquetePromocional p) {

        if (p == null) {
            mensaje = "El paquete no puede ser nulo.";
            return false;
        }

        if (p.getNombre() == null || p.getNombre().trim().isEmpty()) {
            mensaje = "El nombre es obligatorio.";
            return false;
        }

        if (p.getPrecioPromocional() <= 0) {
            mensaje = "El precio debe ser mayor a cero.";
            return false;
        }

        if (p.getContadorJuguetes() == 0
                && p.getContadorServicios() == 0) {

            mensaje = "Debe agregar elementos al paquete.";
            return false;
        }

        for (int i = 0; i < p.getContadorJuguetes(); i++) {

            Juguete j = p.getJuguete(i);

            if (j == null || gestionJuguetes.buscar(j.getCodigo()) != j) {
                mensaje = "Hay un juguete que no existe en el catálogo.";
                return false;
            }
        }

        for (int i = 0; i < p.getContadorServicios(); i++) {

            ServicioAdicional s = p.getServicio(i);

            if (s == null || gestionServicios.buscar(s.getCodigo()) != s) {
                mensaje = "Hay un servicio que no existe en el catálogo.";
                return false;
            }
        }

        return true;
    }
    
}
