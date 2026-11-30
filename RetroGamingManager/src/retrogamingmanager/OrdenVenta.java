

package retrogamingmanager;

public class OrdenVenta {
    private int numero;
    private double total;
    private Fecha fechaEntrega;
    private Hora horaEntrega;
    private String tipoOrden = "Venta";
    private String tipoEntrega = "Tienda";
    private String estado = "Pendiente";
    private String estadoJuguetes = "Disponible";
    private double adelanto;
    private double adelantoDevuelto;
    private double adelantoRetenido;
    private String dniVendedor = "";
    private String dniCliente = "";
    private String dniAlmacenero = "";
    private LineaDeOrden[] detalles = new LineaDeOrden[0];
    private Fecha fechaFinalizacion;
    private CuentaDeOrden cuenta;
    private LineaDeOrden[] inventario = new LineaDeOrden[0];

    public OrdenVenta(int numero, double total, Fecha fechaEntrega, Hora horaEntrega) {
        this.numero = numero;
        this.total = total;
        this.fechaEntrega = fechaEntrega;
        this.horaEntrega = horaEntrega;
    }
    
    public OrdenVenta(int numero, double total, Fecha fechaEntrega, Hora horaEntrega, String tipoOrden, String tipoEntrega) {
        this(numero, total, fechaEntrega, horaEntrega);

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


    void registrarDatosDeVenta(String dniVendedor, String dniCliente, CuentaDeOrden cuenta,
            LineaDeOrden[] inventario) {
        this.dniVendedor = dniVendedor;
        this.dniCliente = dniCliente;
        this.cuenta = cuenta;
        this.detalles = cuenta.getDetalles();
        this.inventario = copiarDetalles(inventario);
    }

    CuentaDeOrden getCuenta() {
        return cuenta;
    }

    LineaDeOrden[] getInventario() {
        return copiarDetalles(inventario);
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

    public LineaDeOrden[] getDetalles() {
        return copiarDetalles(detalles);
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
        if (adelantoDevuelto > 0) {
            return String.format("Adelanto devuelto: S/ %.2f.", adelantoDevuelto);
        }
        if (adelantoRetenido > 0) {
            return String.format("Adelanto retenido: S/ %.2f por gastos administrativos.", adelantoRetenido);
        }
        if ("Cancelada".equals(estado)) {
            return "No hay adelanto registrado.";
        }
        return "";
    }

    void confirmarAdelanto() {
        adelanto = total * 0.5;
        if (cuenta != null) {
            cuenta.registrarAdelanto(adelanto);
        }
        estado = "Confirmada";
    }

    void preparar(String dniAlmacenero) {
        this.dniAlmacenero = dniAlmacenero;
        estadoJuguetes = "Apartado";
        estado = "En Preparación";
    }

    void finalizar() {
        fechaFinalizacion = new Fecha();
        estadoJuguetes = "Vendido";
        estado = "Finalizada";
    }

    void cancelar(double adelantoDevuelto, double adelantoRetenido) {
        this.adelantoDevuelto = adelantoDevuelto;
        this.adelantoRetenido = adelantoRetenido;
        estadoJuguetes = "Disponible";
        estado = "Cancelada";
    }

    long minutosHastaEntrega(Fecha fecha, Hora hora) {
        long dias = fechaEntrega.enDias() - fecha.enDias();
        return dias * 1440 + horaEntrega.enMinutos() - hora.enMinutos();
    }
    private LineaDeOrden[] copiarDetalles(LineaDeOrden[] originales) {
        LineaDeOrden[] copia = new LineaDeOrden[originales.length];
        for (int i = 0; i < originales.length; i++) {
            copia[i] = originales[i];
        }
        return copia;
    }
}
