package retrogamingmanager;

/**
 *
 * @author camila
 */
public class ReporteProductividad extends ReporteGerencial {
    private GestionPersonal personal;
    private GestionEstadoOrden ordenes;

    public ReporteProductividad(GestionPersonal personal, GestionEstadoOrden ordenes) {
        super("Productividad del personal");
        this.personal = personal;
        this.ordenes = ordenes;
    }

    public int getCantidadEmpleados() {
        return personal.getContador();
    }

    public Empleados obtenerEmpleado(int indice) {
        return personal.obtener(indice);
    }

    public int contarOrdenesRegistradas(String dni) {
        int cantidad = 0;
        for (int i = 0; i < ordenes.getContador(); i++) {
            if (dni.equals(ordenes.obtener(i).getDniVendedor())) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int contarPaquetesVerificados(String dni) {
        int cantidad = 0;
        for (int i = 0; i < ordenes.getContador(); i++) {
            OrdenVenta orden = ordenes.obtener(i);
            if (dni.equals(orden.getDniAlmacenero())) {
                LineaDeOrden[] detalles = orden.getDetalles();
                for (int j = 0; j < detalles.length; j++) {
                    if ("Paquete".equals(detalles[j].getTipo())) {
                        cantidad += detalles[j].getCantidad();
                    }
                }
            }
        }
        return cantidad;
    }
}
