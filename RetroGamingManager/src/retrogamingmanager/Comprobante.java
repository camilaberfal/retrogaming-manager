package retrogamingmanager;

/**
 *
 * @author camila
 */
public class Comprobante {
    private int numero;
    private String tipo;
    private String ruc;
    private String razonSocial;
    private CuentaDeOrden cuenta;
    private Fecha fechaEmision;

    Comprobante(int numero, String tipo, String ruc, String razonSocial, CuentaDeOrden cuenta) {
        this.numero = numero;
        this.tipo = tipo;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.cuenta = cuenta;
        fechaEmision = new Fecha();
    }

    public String[] obtenerResumenParaPantalla() {
        String[] detalle = cuenta.obtenerResumenParaPantalla();
        boolean factura = "Factura".equals(tipo);
        int cabecera = 3;
        if (factura) {
            cabecera += 2;
        }

        String[] filas = new String[cabecera + detalle.length];
        filas[0] = tipo + " N.° " + numero;
        filas[1] = "Fecha de emisión: " + fechaEmision.mostrarFecha();
        if (factura) {
            filas[2] = "RUC: " + ruc;
            filas[3] = "Razón social: " + razonSocial;
        }
        filas[cabecera - 1] = "";
        for (int i = 0; i < detalle.length; i++) {
            filas[cabecera + i] = detalle[i];
        }
        return filas;
    }

    public Fecha getFechaEmision() {
        return fechaEmision;
    }

    public int getNumero() {
        return numero;
    }

    public int getNumeroOrden() {
        return cuenta.numeroOrden;
    }

    public String getTipo() {
        return tipo;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public LineaDeOrden[] getDetalles() {
        return cuenta.getDetalles();
    }

    public double getDescuento() {
        return cuenta.descuento;
    }

    public double getEnvio() {
        return cuenta.envio;
    }

    public double getSubtotal() {
        return cuenta.subtotal;
    }

    public double getIgv() {
        return cuenta.igv;
    }

    public double getTotal() {
        return cuenta.getTotal();
    }

    public double getAdelanto() {
        return cuenta.adelanto;
    }

    public double getSaldo() {
        return cuenta.getSaldo();
    }
}
