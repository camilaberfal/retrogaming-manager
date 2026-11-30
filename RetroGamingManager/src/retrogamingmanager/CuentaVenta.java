package retrogamingmanager;

/**
 *
 * @author camila
 */
public class CuentaVenta {
    int numeroOrden;
    private DetalleVenta[] detalles;
    double descuento;
    double envio;
    double subtotal;
    double igv;
    double adelanto;
    private double total;
    private double saldo;

    CuentaVenta(int numeroOrden, DetalleVenta[] detalles, double descuento, double envio, double subtotal, double igv, double adelanto) {
        this.numeroOrden = numeroOrden;
        this.detalles = copiarDetalles(detalles);
        this.descuento = descuento;
        this.envio = envio;
        this.subtotal = subtotal;
        this.igv = igv;
        total = subtotal + igv;
        registrarAdelanto(adelanto);
    }

    DetalleVenta[] getDetalles() {
        return copiarDetalles(detalles);
    }

    void registrarAdelanto(double adelanto) {
        this.adelanto = adelanto;
        saldo = total - adelanto;
    }

    public double getTotal() {
        return total;
    }

    public double getSaldo() {
        return saldo;
    }

    public String[] obtenerResumenParaPantalla() {
        String[] filas = new String[detalles.length + 10];
        filas[0] = "Orden N.° " + numeroOrden;
        filas[1] = "";
        int fila = 2;
        for (int indice = 0; indice < detalles.length; indice++) {
            DetalleVenta detalle = detalles[indice];
            filas[fila++] = String.format("%s - %s: %d × S/ %.2f = S/ %.2f",
                    detalle.getTipo(), detalle.getNombre(), detalle.getCantidad(),
                    detalle.getPrecioUnitario(), detalle.getImporte());
        }
        filas[fila++] = "";
        filas[fila++] = String.format("Descuento: S/ %.2f", descuento);
        filas[fila++] = String.format("Envío: S/ %.2f", envio);
        filas[fila++] = String.format("Subtotal: S/ %.2f", subtotal);
        filas[fila++] = String.format("IGV: S/ %.2f", igv);
        filas[fila++] = String.format("Total: S/ %.2f", total);
        filas[fila++] = String.format("Adelanto: S/ %.2f", adelanto);
        filas[fila] = String.format("Saldo a pagar: S/ %.2f", saldo);
        return filas;
    }
    private DetalleVenta[] copiarDetalles(DetalleVenta[] originales) {
        DetalleVenta[] copia = new DetalleVenta[originales.length];
        for (int i = 0; i < originales.length; i++) {
            copia[i] = originales[i];
        }
        return copia;
    }
}
