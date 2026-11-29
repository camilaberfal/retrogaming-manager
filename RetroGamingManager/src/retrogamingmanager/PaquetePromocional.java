/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package retrogamingmanager;


public class PaquetePromocional {
    
    private String nombre;
    private double precioPromocional;
    private Juguete[] juguetes;
    private ServicioAdicional[] servicios;
    private int contadorJuguetes;
    private int contadorServicios;
    private String mensaje;

    public PaquetePromocional(String nombre, double precioPromocional) {
        this.nombre = nombre;
        this.precioPromocional = precioPromocional;
        juguetes = new Juguete[10];
        servicios = new ServicioAdicional[10];
        contadorJuguetes = 0;
        contadorServicios = 0;
        mensaje = "";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioPromocional() {
        return precioPromocional;
    }

    public void setPrecioPromocional(double precioPromocional) {
        this.precioPromocional = precioPromocional;
    }

    public int getContadorJuguetes() {
        return contadorJuguetes;
    }

    public int getContadorServicios() {
        return contadorServicios;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Juguete getJuguete(int posicion) {
        if (posicion >= 0 && posicion < contadorJuguetes) {
            return juguetes[posicion];
        }
        return null;
    }

    public ServicioAdicional getServicio(int posicion) {
        if (posicion >= 0 && posicion < contadorServicios) {
            return servicios[posicion];
        }
        return null;
    }

    
    public void agregarJuguete(Juguete j) {

        if (j == null) {
            mensaje = "El juguete no existe.";
            return;
        }

        if (contadorJuguetes == juguetes.length) {
            mensaje = "No hay espacio para más juguetes.";
            return;
        }

        for (int i = 0; i < contadorJuguetes; i++) {
            if (juguetes[i].getCodigo().equalsIgnoreCase(j.getCodigo())) {
                mensaje = "El juguete ya está incluido en el paquete.";
                return;
            }
        }

        juguetes[contadorJuguetes] = j;
        contadorJuguetes++;

        mensaje = "Juguete agregado correctamente.";
    }

    
    public void agregarServicio(ServicioAdicional s) {

        if (s == null) {
            mensaje = "El servicio no existe.";
            return;
        }

        if (contadorServicios == servicios.length) {
            mensaje = "No hay espacio para más servicios.";
            return;
        }

        for (int i = 0; i < contadorServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(s.getCodigo())) {
                mensaje = "El servicio ya está incluido en el paquete.";
                return;
            }
        }

        servicios[contadorServicios] = s;
        contadorServicios++;

        mensaje = "Servicio agregado correctamente.";
    }
    
    
    public void quitarJuguete(int posicion) {

        if (posicion < 0 || posicion >= contadorJuguetes) {
            mensaje = "Posición de juguete no válida.";
            return;
        }

        for (int i = posicion; i < contadorJuguetes - 1; i++) {
            juguetes[i] = juguetes[i + 1];
        }

        juguetes[contadorJuguetes - 1] = null;
        contadorJuguetes--;

        mensaje = "Juguete quitado correctamente.";
    }
    
    public void quitarServicio(int posicion) {

        if (posicion < 0 || posicion >= contadorServicios) {
            mensaje = "Posición de servicio no válida.";
            return;
        }

        for (int i = posicion; i < contadorServicios - 1; i++) {
            servicios[i] = servicios[i + 1];
        }

        servicios[contadorServicios - 1] = null;
        contadorServicios--;

        mensaje = "Servicio quitado correctamente.";
    }
    
}
