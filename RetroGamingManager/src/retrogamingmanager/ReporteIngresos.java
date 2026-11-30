package retrogamingmanager;

/**
 *
 * @author camila
 */
public class ReporteIngresos extends ReporteGerencial {
    private double juguetes;
    private double servicios;
    private double paquetes;

    public ReporteIngresos(FacturacionAutomatica facturacion, Fecha desde, Fecha hasta) {
        super("Ingresos por concepto");
        for (int i = 0; i < facturacion.getCantidadComprobantes(); i++) {
            Comprobante comprobante = facturacion.obtener(i);
            if (!estaEnPeriodo(comprobante.getFechaEmision(), desde, hasta)) {
                continue;
            }

            DetalleVenta[] detalles = comprobante.getDetalles();
            for (int j = 0; j < detalles.length; j++) {
                String tipo = detalles[j].getTipo();
                double importe = detalles[j].getImporte();
                if ("Juguete".equals(tipo)) {
                    juguetes += importe;
                } else if ("Servicio".equals(tipo)) {
                    servicios += importe;
                } else if ("Paquete".equals(tipo)) {
                    paquetes += importe;
                }
            }
            juguetes -= comprobante.getDescuento();
        }

    }

    public double getJuguetes() {
        return juguetes;
    }

    public double getServicios() {
        return servicios;
    }

    public double getPaquetes() {
        return paquetes;
    }

    public double getTotal() {
        return juguetes + servicios + paquetes;
    }
}
