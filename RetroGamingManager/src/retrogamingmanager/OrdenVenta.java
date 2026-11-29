

package retrogamingmanager;

public class OrdenVenta {
    private final int numero;
    private final double total;
    private final Fecha fechaEntrega;
    private final Hora horaEntrega;
    private String tipoOrden = "Venta";
    private String tipoEntrega = "Tienda";
    private String estado = "Pendiente";
    private String estadoJuguetes = "Disponible";
    private double adelanto;
    private String resultadoAdelanto = "";
    private String dniVendedor = "";
    private String dniCliente = "";
    private String dniAlmacenero = "";
    private DetalleVenta[] detalles = new DetalleVenta[0];
    private Fecha fechaFinalizacion;

    public OrdenVenta(int numero, double total, Fecha fechaEntrega, Hora horaEntrega) {
        if (numero < 1) {
            throw new IllegalArgumentException(
                    "El número de orden debe ser mayor a cero.");
        }

        if (!Double.isFinite(total) || total <= 0) {
            throw new IllegalArgumentException(
                    "El total debe ser mayor a cero y válido.");
        }

        if (fechaEntrega == null) {
            throw new IllegalArgumentException(
                    "Debe ingresar una fecha de entrega.");
        }

        if (horaEntrega == null) {
            throw new IllegalArgumentException(
                    "Debe ingresar una hora de entrega.");
        }

        this.numero = numero;
        this.total = total;
        this.fechaEntrega = fechaEntrega;
        this.horaEntrega = horaEntrega;
    }
    
    public OrdenVenta(int numero, double total, Fecha fechaEntrega, Hora horaEntrega, String tipoOrden, String tipoEntrega) {
        this(numero, total, fechaEntrega, horaEntrega);

        if (tipoOrden == null || (!tipoOrden.equals("Venta") && !tipoOrden.equals("Apartado"))) {
            throw new IllegalArgumentException("El tipo de orden no es válido.");
        }

        if (tipoEntrega == null || (!tipoEntrega.equals("Tienda") && !tipoEntrega.equals("Delivery"))) {
            throw new IllegalArgumentException("El tipo de entrega no es válido.");
        }

        this.tipoOrden = tipoOrden;
        this.tipoEntrega = tipoEntrega;
    }
    

    public int getNumero() {
        return numero;
    }
    
    public String getTipoOrden() {
        return tipoOrden;
    }

    public String getTipoEntrega() {
        return tipoEntrega;
    }


    void registrarDatosDeVenta(String dniVendedor, String dniCliente, DetalleVenta[] detalles) {
        this.dniVendedor = dniVendedor;
        this.dniCliente = dniCliente;

        if (detalles == null) {
            this.detalles = new DetalleVenta[0];
        } else {
            this.detalles = detalles.clone();
        }
    }

    public String getDniVendedor() {
        return dniVendedor;
    }

    public String getDniCliente() {
        return dniCliente;
    }

    public String getDniAlmacenero() {
        return dniAlmacenero;
    }

    public DetalleVenta[] getDetalles() {
        return detalles.clone();
    }

    public Fecha getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public double getTotal() {
        return total;
    }

    public Fecha getFechaEntrega() {
        return fechaEntrega;
    }

    public Hora getHoraEntrega() {
        return horaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public String getEstadoJuguetes() {
        return estadoJuguetes;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public String getResultadoAdelanto() {
        return resultadoAdelanto;
    }

    void confirmarAdelanto() {
        adelanto = Math.round(total * 50) / 100.0;
        estado = "Confirmada";
    }

    void preparar(String dniAlmacenero) {
        this.dniAlmacenero = dniAlmacenero;
        estadoJuguetes = "Apartado";
        estado = "En Preparación";
    }

    void finalizar() {
        fechaFinalizacion = Fecha.hoy();
        estadoJuguetes = "Vendido";
        estado = "Finalizada";
    }

    void cancelar(String resultadoAdelanto) {
        this.resultadoAdelanto = resultadoAdelanto;
        estadoJuguetes = "Disponible";
        estado = "Cancelada";
    }

    long minutosHastaEntrega(Fecha fecha, Hora hora) {
        long dias = fechaEntrega.enDias() - fecha.enDias();
        return dias * 1440 + horaEntrega.enMinutos() - hora.enMinutos();
    }
}
