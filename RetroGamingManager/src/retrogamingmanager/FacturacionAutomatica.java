package retrogamingmanager;

/**
 *
 * @author camila
 */
public class FacturacionAutomatica {
    private double TASA_IGV = 0.18;
    private Comprobante[] comprobantes;
    private int cantidadComprobantes;

    public FacturacionAutomatica(int capacidad) {
        comprobantes = new Comprobante[capacidad];
        cantidadComprobantes = 0;
    }

    public String generarBoletaDePago(CuentaDeOrden cuenta) {
        return registrarComprobante(cuenta, "Boleta", "", "");
    }

    public String generarFacturaDePago(CuentaDeOrden cuenta, String ruc, String razonSocial) {
        if (ruc.equals("") || razonSocial.equals("")) {
            return "Ingresa el RUC y la razón social.";
        }

        return registrarComprobante(cuenta, "Factura", ruc, razonSocial);
    }

    private String registrarComprobante(CuentaDeOrden cuenta, String tipo, String ruc, String razonSocial) {
        if (tieneComprobante(cuenta.numeroOrden)) {
            return "La orden ya tiene un comprobante.";
        }
        int numero = cantidadComprobantes + 1;
        comprobantes[cantidadComprobantes] = new Comprobante(numero, tipo, ruc, razonSocial, cuenta);
        cantidadComprobantes++;
        return "Se emitió el comprobante N.º " + numero + ".";
    }

    public boolean tieneComprobante(int numeroOrden) {
        return buscarComprobante(numeroOrden) != null;
    }

    public Comprobante buscarComprobante(int numeroOrden) {
        for (int i = 0; i < cantidadComprobantes; i++) {
            if (comprobantes[i].getNumeroOrden() == numeroOrden) {
                return comprobantes[i];
            }
        }
        return null;
    }

    CuentaDeOrden calcularMontosDeLaOrden(int numero, Clientes cliente, LineaDeOrden[] detalles, double envio) {
        double sumaDetalles = 0;
        double sumaJuguetes = 0;
        for (int indice = 0; indice < detalles.length; indice++) {
            LineaDeOrden detalle = detalles[indice];
            double importe = detalle.getImporte();
            sumaDetalles += importe;
            if ("Juguete".equals(detalle.getTipo())) {
                sumaJuguetes += importe;
            }
        }

        double descuento = sumaJuguetes * cliente.calcularDescuento();
        double subtotal = sumaDetalles - descuento + envio;
        double igv = subtotal * TASA_IGV;
        return new CuentaDeOrden(numero, detalles, descuento, envio, subtotal, igv, 0);
    }

    public Comprobante obtener(int indice) {
        return comprobantes[indice];
    }

    public int getCantidadComprobantes() {
        return cantidadComprobantes;
    }

}
