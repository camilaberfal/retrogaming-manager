

package retrogamingmanager;

public class GestionOrdenVenta {
    
    static final int CAPACIDAD = 100;

    private final OrdenVenta[] ordenes = new OrdenVenta[CAPACIDAD];
    private int cont;
    private GestionJuguetes gestionJuguetes;
    private GestionServicios gestionServicios;
    private GestionPaquetes gestionPaquetes;
    private GestionClientes gestionClientes;

    public GestionOrdenVenta() {

    }

    public GestionOrdenVenta(GestionJuguetes gestionJuguetes, GestionServicios gestionServicios, GestionPaquetes gestionPaquetes, GestionClientes gestionClientes) {
        this.gestionJuguetes = gestionJuguetes;
        this.gestionServicios = gestionServicios;
        this.gestionPaquetes = gestionPaquetes;
        this.gestionClientes = gestionClientes;
    }

    public String crearOrden(double total, Fecha fechaEntrega, Hora horaEntrega) {
        return crearOrden(total, fechaEntrega, horaEntrega, "", "", new DetalleVenta[0]);
    }

    public String crearOrden(double total, Fecha fechaEntrega, Hora horaEntrega, String dniVendedor, String dniCliente, DetalleVenta[] detalles) {
        return crearOrden(total, fechaEntrega, horaEntrega, dniVendedor, dniCliente, detalles, "Venta", "Tienda");
    }
    
    public String crearOrden(double total, Fecha fechaEntrega, Hora horaEntrega, String dniVendedor, String dniCliente, DetalleVenta[] detalles, String tipoOrden, String tipoEntrega) {
        String error = validarDatosGenerales(total, fechaEntrega, horaEntrega, dniVendedor, dniCliente, detalles, tipoOrden, tipoEntrega);  
        if (error != null) {
            return error;
        }

        error = validarInventario(detalles);
        if (error != null) {
            return error;
        }

        double totalCalculado = 0;
        for (int i = 0; i < detalles.length; i++) {
            totalCalculado += detalles[i].getImporte();
        }
        totalCalculado = FacturacionAutomatica.redondear(totalCalculado);

        if (Math.abs(totalCalculado - total) > 0.009) {
            return "El total no coincide con los productos.";
        }


        int numero = cont + 1;
        OrdenVenta orden = new OrdenVenta(numero, totalCalculado, fechaEntrega, horaEntrega, tipoOrden, tipoEntrega);
        orden.registrarDatosDeVenta(dniVendedor, dniCliente, detalles);

        ordenes[cont] = orden;
        cont++;

        return "Se creó la orden N.° " + numero + ".";
    }
    

    public int buscar(int numero) {
        for (int i = 0; i < cont; i++) {
            if (ordenes[i].getNumero() == numero) {
                return i;
            }
        }
        return -1;
    }

    public int getContador() {
        return cont;
    }

    public OrdenVenta obtener(int indice) {
        return ordenes[indice];
    }
    
    private Juguete buscarJuguetePorCodigo(String codigo) {
        if (gestionJuguetes == null || codigo == null) {
            return null;
        }

        for (int i = 0; i < gestionJuguetes.getContador(); i++) {
            Juguete juguete = gestionJuguetes.getJuguete(i);

            if (juguete.getCodigo().equals(codigo)) {
                return juguete;
            }
        }
        return null;
    } 
    
    
    private int buscarJugueteEnOrdenActiva(String codigo) {
        for (int i = 0; i < cont; i++) {
            OrdenVenta orden = ordenes[i];
            String estado = orden.getEstado();

            if (estado.equals("Pendiente") || estado.equals("Confirmada") || estado.equals("En Preparación")) {
                int cantidad = contarUnidades(orden.getDetalles(), "Juguete", codigo);

                if (cantidad > 0) {
                    return orden.getNumero();
                }
            }
        }
        return -1;
    }
    
    private ServicioAdicional buscarServicioPorCodigo(String codigo) {
        if (gestionServicios == null || codigo == null) {
            return null;
        }

        for (int i = 0; i < gestionServicios.getContador(); i++) {
            ServicioAdicional servicio = gestionServicios.getServicio(i);

            if (servicio.getCodigo().equals(codigo)) {
                return servicio;
            }
        }
        return null;
    }
    
    
    private int contarUnidades(DetalleVenta[] detalles,
        String tipo, String codigo) {
        int cantidad = 0;

        for (int i = 0; i < detalles.length; i++) {
            DetalleVenta d = detalles[i];

            if (d.getTipo().equals(tipo) && d.getCodigo().equals(codigo)) {
                cantidad += d.getCantidad();
            }

            if (d.getTipo().equals("Paquete")) {
                PaquetePromocional p = gestionPaquetes.buscar(d.getNombre());

                if (p != null) {
                    if (tipo.equals("Juguete")) {
                        for (int j = 0; j < p.getContadorJuguetes(); j++) {
                            if (p.getJuguete(j).getCodigo().equals(codigo)) {
                                cantidad += d.getCantidad();
                            }
                        }
                    } else if (tipo.equals("Servicio")) {
                        for (int j = 0; j < p.getContadorServicios(); j++) {
                            if (p.getServicio(j).getCodigo().equals(codigo)) {
                                cantidad += d.getCantidad();
                            }
                        }
                    }
                }
            }
        }
        return cantidad;
    }
    
    private String validarInventario(DetalleVenta[] detalles) {
        if (gestionJuguetes == null || gestionServicios == null || gestionPaquetes == null) {
            return "No se han conectado los catálogos.";
        }

        for (int i = 0; i < detalles.length; i++) {
            DetalleVenta d = detalles[i];

            if (d.getTipo().equals("Juguete")) {
                if (buscarJuguetePorCodigo(d.getCodigo()) == null) {
                    return "El juguete " + d.getCodigo() + " no está registrado.";
                }
            } else if (d.getTipo().equals("Servicio")) {
                if (buscarServicioPorCodigo(d.getCodigo()) == null) {
                    return "El servicio " + d.getCodigo() + " no está registrado.";
                }

            } else if (d.getTipo().equals("Paquete")) {

                PaquetePromocional p = gestionPaquetes.buscar(d.getNombre());

                if (p == null) {
                    return "El paquete no está registrado.";
                }

                if (p.getContadorJuguetes() == 0 && p.getContadorServicios() == 0) {
                    return "El paquete no tiene componentes.";
                }

                if (d.getPrecioUnitario() != FacturacionAutomatica.redondear(p.getPrecioPromocional())) {
                    return "El precio del paquete no coincide.";
                }

                for (int j = 0; j < p.getContadorJuguetes(); j++) {
                    String codigo = p.getJuguete(j).getCodigo();

                    if (buscarJuguetePorCodigo(codigo) == null) {
                        return "El juguete " + codigo + " del paquete ya no existe.";
                    }
                }

                for (int j = 0; j < p.getContadorServicios(); j++) {
                    String codigo = p.getServicio(j).getCodigo();

                    if (buscarServicioPorCodigo(codigo) == null) {
                        return "El servicio " + codigo + " del paquete ya no existe.";
                    }
                }
            } else {
                return "El tipo de producto no es válido.";
            }
        }


        for (int i = 0; i < gestionJuguetes.getContador(); i++) {
            Juguete j = gestionJuguetes.getJuguete(i);
            int cantidad = contarUnidades(detalles, "Juguete", j.getCodigo());

            if (cantidad > 0) {
                if (!j.getEstado().equals("Disponible")) {
                    return "El juguete " + j.getCodigo() + " no está disponible.";
                }

                if (cantidad > j.getStock()) {
                    return "Stock insuficiente del juguete " + j.getCodigo() + ".";
                }

                int ordenActiva = buscarJugueteEnOrdenActiva(j.getCodigo());

                if (ordenActiva != -1) {
                    return "El juguete " + j.getCodigo() + " ya está en la orden activa N.° " + ordenActiva + ".";
                }
            }
        }


        for (int i = 0; i < gestionServicios.getContador(); i++) {
            ServicioAdicional s = gestionServicios.getServicio(i);
            int cantidad = contarUnidades(detalles, "Servicio", s.getCodigo());

            if (cantidad > 0) {
                int reservadas = 0;
                for (int j = 0; j < cont; j++) {
                    OrdenVenta orden = ordenes[j];
                    String estado = orden.getEstado();

                    if (estado.equals("Pendiente") || estado.equals("Confirmada") || estado.equals("En Preparación")) {
                        reservadas += contarUnidades(orden.getDetalles(), "Servicio", s.getCodigo());
                    }
                }

                if (cantidad + reservadas > s.getStock()) {
                    return "Stock insuficiente del servicio " + s.getCodigo() + ".";
                }
            }
        }
        return null;
    }
    
    
    private String validarDatosGenerales(double total, Fecha fechaEntrega, Hora horaEntrega, String dniVendedor, String dniCliente, DetalleVenta[] detalles, String tipoOrden, String tipoEntrega) {

        if (cont >= CAPACIDAD) {
            return "El registro de órdenes está lleno.";
        }

        if (dniCliente == null || dniCliente.trim().isEmpty()) {
            return "Debe seleccionar un cliente.";
        }

        String errorDni = Validaciones.validarDNI(dniCliente);

        if (errorDni != null) {
            return errorDni;
        }

        if (gestionClientes == null) {
            return "No se ha conectado la gestión de clientes.";
        }

        if (gestionClientes.buscarPorDni(dniCliente) == null) {
            return "El cliente no se encuentra registrado.";
        }

        if (dniVendedor == null || dniVendedor.trim().isEmpty()) {
            return "Debe identificarse al vendedor.";
        }

        if (Validaciones.validarDNI(dniVendedor) != null) {
            return "El DNI del vendedor no es válido.";
        }

        if (fechaEntrega == null) {
            return "Debe ingresar la fecha de entrega.";
        }

        if (horaEntrega == null) {
            return "Debe ingresar la hora de entrega.";
        }

        if (fechaEntrega.enDias() < Fecha.hoy().enDias()) {
            return "La fecha de entrega no puede ser anterior a hoy.";
        }

        if (tipoOrden == null || (!tipoOrden.equals("Venta") && !tipoOrden.equals("Apartado"))) {

            return "Debe seleccionar Venta o Apartado.";
        }

        if (tipoEntrega == null || (!tipoEntrega.equals("Tienda") && !tipoEntrega.equals("Delivery"))) {
            return "Debe seleccionar Tienda o Delivery.";
        }

        if (detalles == null || detalles.length == 0) {
            return "Debe agregar productos a la orden.";
        }

        for (int i = 0; i < detalles.length; i++) {

            if (detalles[i] == null) {
                return "La orden contiene un producto inválido.";
            }

            if (detalles[i].getCantidad() <= 0) {
                return "Las cantidades deben ser mayores a cero.";
            }
        }

        if (!Double.isFinite(total) || total <= 0) {
            return "El total de la orden debe ser válido.";
        }

        return null;
    }
    
}
