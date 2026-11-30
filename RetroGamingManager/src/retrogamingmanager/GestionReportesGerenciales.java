package retrogamingmanager;

/**
 *
 * @author camila
 */
public class GestionReportesGerenciales {
    private GestionEstadoOrden ordenes;
    private GestionPersonal personal;
    private GestionClientes clientes;

    public GestionReportesGerenciales(GestionEstadoOrden ordenes, GestionPersonal personal, GestionClientes clientes) {
        this.ordenes = ordenes;
        this.personal = personal;
        this.clientes = clientes;
    }

    public ReporteRotacion generarRotacion(Fecha desde, Fecha hasta) {
        return new ReporteRotacion(ordenes, desde, hasta);
    }

    public ReporteProductividad generarProductividad() {
        return new ReporteProductividad(personal, ordenes);
    }

    public ReporteClientes generarClientesConMasCompras() {
        return new ReporteClientes(clientes);
    }

    public ReporteIngresos generarIngresos(Fecha desde, Fecha hasta) {
        return new ReporteIngresos(ordenes.getFacturacion(), desde, hasta);
    }

    public String validarPeriodo(Fecha desde, Fecha hasta) {
        if (desde == null || hasta == null || !desde.esValida() || !hasta.esValida()) {
            return "Ingresa fechas válidas en formato DD/MM/AAAA.";
        }
        if (desde.enDias() > hasta.enDias()) {
            return "La fecha Desde debe ser anterior o igual a Hasta.";
        }
        return null;
    }
}
