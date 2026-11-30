

package retrogamingmanager;



public class GestionOrdenVenta {
    private Validaciones validaciones = new Validaciones();
    
    private double COSTO_DELIVERY = 10;

    private OrdenVenta[] ordenes = new OrdenVenta[100];
    private int cont;
    private FacturacionAutomatica facturacion = new FacturacionAutomatica(ordenes.length);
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
        return crearOrden(total, fechaEntrega, horaEntrega, "", "", new LineaDeOrden[0]);
    }

    public String crearOrden(double total, Fecha fechaEntrega, Hora horaEntrega, String dniVendedor, String dniCliente, LineaDeOrden[] detalles) {
        return crearOrden(total, fechaEntrega, horaEntrega, dniVendedor, dniCliente, detalles, "Venta", "Tienda");
    }
    
    public String crearOrden(double total, Fecha fechaEntrega, Hora horaEntrega, String dniVendedor, String dniCliente, LineaDeOrden[] detalles, String tipoOrden, String tipoEntrega) {
        String error = validarDatosGenerales(total, fechaEntrega, horaEntrega, dniVendedor, dniCliente, detalles, tipoOrden, tipoEntrega);  
        if (error != null) {
            return error;
        }

        error = validarProductos(detalles);
        if (error != null) {
            return error;
        }

        LineaDeOrden[] inventario = obtenerProductosDeInventario(detalles);
        for (int i = 0; i < inventario.length; i++) {
            LineaDeOrden juguete = inventario[i];
            if ("Juguete".equals(juguete.getTipo())) {
                for (int j = 0; j < i; j++) {
                    if ("Juguete".equals(inventario[j].getTipo())
                            && juguete.getCodigo().equals(inventario[j].getCodigo())) {
                        return "El juguete " + juguete.getCodigo() + " está repetido en la orden.";
                    }
                }
            }
        }

        error = validarExistencias(inventario, null);
        if (error != null) {
            return error;
        }

        double totalCalculado = 0;
        for (int i = 0; i < detalles.length; i++) {
            totalCalculado += detalles[i].getImporte();
        }

        double diferencia = totalCalculado - total;
        if (diferencia > 0.009 || diferencia < -0.009) {
            return "El total no coincide con los productos.";
        }


        int numero = cont + 1;
        Clientes cliente = gestionClientes.buscarPorDni(dniCliente);
        double envio = 0;
        if ("Delivery".equals(tipoEntrega)) {
            envio = COSTO_DELIVERY;
        }
        CuentaDeOrden cuenta = facturacion.calcularMontosDeLaOrden(numero, cliente, detalles, envio);
        if (!(cuenta.getTotal() > 0)) {
            return "El total de la orden debe ser mayor a cero.";
        }
        OrdenVenta orden = new OrdenVenta(numero, cuenta.getTotal(), fechaEntrega, horaEntrega, tipoOrden, tipoEntrega);
        orden.registrarDatosDeVenta(dniVendedor, dniCliente, cuenta, inventario);

        ordenes[cont] = orden;
        cont++;

        return "Se creó la orden N.° " + numero + ".";
    }
    

    FacturacionAutomatica getFacturacion() {
        return facturacion;
    }

    int getCapacidad() {
        return ordenes.length;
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
    
    private int buscarJugueteEnOrdenActiva(String codigo, OrdenVenta ordenActual) {
        for (int i = 0; i < cont; i++) {
            OrdenVenta orden = ordenes[i];
            String estado = orden.getEstado();

            if (orden != ordenActual && esEstadoActivo(estado)) {
                long cantidad = contarUnidades(orden.getInventario(), "Juguete", codigo);

                if (cantidad > 0) {
                    return orden.getNumero();
                }
            }
        }
        return -1;
    }
    
    public int contarJuguetesApartados(String codigo) {
        int cantidad = 0;
        for (int i = 0; i < cont; i++) {
            OrdenVenta orden = ordenes[i];
            if ("En Preparación".equals(orden.getEstado())) {
                cantidad += (int) contarUnidades(orden.getInventario(), "Juguete", codigo);
            }
        }
        return cantidad;
    }

    private boolean esEstadoActivo(String estado) {
        return estado.equals("Pendiente") || estado.equals("Confirmada") || estado.equals("En Preparación");
    }

    private long contarUnidades(LineaDeOrden[] detalles, String tipo, String codigo) {
        long cantidad = 0;
        for (int indice = 0; indice < detalles.length; indice++) {
            LineaDeOrden detalle = detalles[indice];
            if (detalle.getTipo().equals(tipo) && (codigo != null && detalle.getCodigo().equals(codigo))) {
                cantidad += detalle.getCantidad();
            }
        }
        return cantidad;
    }

    private LineaDeOrden[] obtenerProductosDeInventario(LineaDeOrden[] detalles) {
        int cantidad = 0;
        for (int indice = 0; indice < detalles.length; indice++) {
            LineaDeOrden detalle = detalles[indice];
            if ("Paquete".equals(detalle.getTipo())) {
                PaquetePromocional paquete = gestionPaquetes.buscar(detalle.getNombre());
                cantidad += paquete.getContadorJuguetes() + paquete.getContadorServicios();
            } else {
                cantidad++;
            }
        }

        LineaDeOrden[] productos = new LineaDeOrden[cantidad];
        int posicion = 0;
        for (int indice = 0; indice < detalles.length; indice++) {
            LineaDeOrden detalle = detalles[indice];
            if ("Paquete".equals(detalle.getTipo())) {
                PaquetePromocional paquete = gestionPaquetes.buscar(detalle.getNombre());
                for (int i = 0; i < paquete.getContadorJuguetes(); i++) {
                    Juguete juguete = gestionJuguetes.buscar(paquete.getJuguete(i).getCodigo());
                    productos[posicion++] = new LineaDeOrden("Juguete", juguete.getCodigo(), juguete.getNombre(),
                            0, detalle.getCantidad(), juguete.getCategoria());
                }
                for (int i = 0; i < paquete.getContadorServicios(); i++) {
                    ServicioAdicional servicio = gestionServicios.buscar(paquete.getServicio(i).getCodigo());
                    productos[posicion++] = new LineaDeOrden("Servicio", servicio.getCodigo(), servicio.getNombre(),
                            0, detalle.getCantidad(), "");
                }
            } else {
                productos[posicion++] = detalle;
            }
        }
        return productos;
    }

    private String validarProductos(LineaDeOrden[] detalles) {
        if (gestionJuguetes == null || gestionServicios == null || gestionPaquetes == null) {
            return "No se han conectado los catálogos.";
        }

        for (int indice = 0; indice < detalles.length; indice++) {
            LineaDeOrden detalle = detalles[indice];
            String tipo = detalle.getTipo();
            String codigo = detalle.getCodigo();
            if ("Juguete".equals(tipo) && gestionJuguetes.buscar(codigo) == null) {
                return "El juguete " + codigo + " no está registrado.";
            }
            if ("Servicio".equals(tipo) && gestionServicios.buscar(codigo) == null) {
                return "El servicio " + codigo + " no está registrado.";
            }
            if ("Paquete".equals(tipo)) {
                String error = validarPaquete(detalle);
                if (error != null) {
                    return error;
                }
            }
        }
        return null;
    }

    private String validarPaquete(LineaDeOrden detalle) {
        PaquetePromocional paquete = gestionPaquetes.buscar(detalle.getNombre());
        if (paquete == null) {
            return "El paquete no está registrado.";
        }
        if (paquete.getContadorJuguetes() == 0 && paquete.getContadorServicios() == 0) {
            return "El paquete no tiene componentes.";
        }
        double precio = paquete.getPrecioPromocional();
        if (detalle.getPrecioUnitario() != precio) {
            return "El precio del paquete no coincide.";
        }
        for (int i = 0; i < paquete.getContadorJuguetes(); i++) {
            String codigo = paquete.getJuguete(i).getCodigo();
            if (gestionJuguetes.buscar(codigo) == null) {
                return "El juguete " + codigo + " del paquete ya no existe.";
            }
        }
        for (int i = 0; i < paquete.getContadorServicios(); i++) {
            String codigo = paquete.getServicio(i).getCodigo();
            if (gestionServicios.buscar(codigo) == null) {
                return "El servicio " + codigo + " del paquete ya no existe.";
            }
        }
        return null;
    }

    private String validarExistencias(LineaDeOrden[] detalles, OrdenVenta ordenActual) {
        String error = validarExistenciasJuguetes(detalles, ordenActual);
        if (error != null) {
            return error;
        }
        return validarExistenciasServicios(detalles, ordenActual);
    }

    private String validarExistenciasJuguetes(LineaDeOrden[] detalles, OrdenVenta ordenActual) {
        for (int i = 0; i < gestionJuguetes.getContador(); i++) {
            Juguete juguete = gestionJuguetes.getJuguete(i);
            String codigo = juguete.getCodigo();
            long cantidad = contarUnidades(detalles, "Juguete", codigo);
            if (cantidad == 0) {
                continue;
            }
            if (!"Disponible".equals(juguete.getEstado())) {
                return "El juguete " + codigo + " no está disponible.";
            }
            if (cantidad > juguete.getStock()) {
                return "Stock insuficiente del juguete " + codigo + ".";
            }
            int ordenActiva = buscarJugueteEnOrdenActiva(codigo, ordenActual);
            if (ordenActiva != -1) {
                return "El juguete " + codigo + " ya está en la orden activa N.° " + ordenActiva + ".";
            }
        }

        return null;
    }

    private String validarExistenciasServicios(LineaDeOrden[] detalles, OrdenVenta ordenActual) {
        for (int i = 0; i < gestionServicios.getContador(); i++) {
            ServicioAdicional servicio = gestionServicios.getServicio(i);
            String codigo = servicio.getCodigo();
            long cantidad = contarUnidades(detalles, "Servicio", codigo);
            if (cantidad > 0 && cantidad + contarServiciosReservados(codigo, ordenActual) > servicio.getStock()) {
                return "Stock insuficiente del servicio " + codigo + ".";
            }
        }
        return null;
    }

    private long contarServiciosReservados(String codigo, OrdenVenta ordenActual) {
        long cantidad = 0;
        for (int i = 0; i < cont; i++) {
            OrdenVenta orden = ordenes[i];
            if (orden != ordenActual && esEstadoActivo(orden.getEstado())) {
                cantidad += contarUnidades(orden.getInventario(), "Servicio", codigo);
            }
        }
        return cantidad;
    }

    String descontarInventario(OrdenVenta orden) {
        LineaDeOrden[] productos = orden.getInventario();
        String error = validarProductos(productos);
        if (error != null) {
            return error;
        }
        error = validarExistencias(productos, orden);
        if (error != null) {
            return error;
        }

        for (int i = 0; i < gestionJuguetes.getContador(); i++) {
            Juguete juguete = gestionJuguetes.getJuguete(i);
            boolean descontado = descontarStock(juguete, "Juguete", productos);
            if (descontado && juguete.getStock() == 0) {
                juguete.setEstado("Vendido");
            }
        }
        for (int i = 0; i < gestionServicios.getContador(); i++) {
            ServicioAdicional servicio = gestionServicios.getServicio(i);
            descontarStock(servicio, "Servicio", productos);
        }
        return null;
    }

    private boolean descontarStock(ConStock producto, String tipo, LineaDeOrden[] detalles) {
        int cantidad = (int) contarUnidades(detalles, tipo, producto.getCodigo());
        if (cantidad <= 0) {
            return false;
        }
        producto.setStock(producto.getStock() - cantidad);
        return true;
    }

    private String validarDatosGenerales(double total, Fecha fechaEntrega, Hora horaEntrega, String dniVendedor, String dniCliente, LineaDeOrden[] detalles, String tipoOrden, String tipoEntrega) {

        if (cont >= ordenes.length) {
            return "El registro de órdenes está lleno.";
        }

        if (dniCliente == null || dniCliente.length() == 0) {
            return "Debe seleccionar un cliente.";
        }

        String errorDni = validaciones.validarDNI(dniCliente);

        if (errorDni != null) {
            return errorDni;
        }

        if (gestionClientes == null) {
            return "No se ha conectado la gestión de clientes.";
        }

        if (gestionClientes.buscarPorDni(dniCliente) == null) {
            return "El cliente no se encuentra registrado.";
        }

        if (dniVendedor == null || dniVendedor.length() == 0) {
            return "Debe identificarse al vendedor.";
        }

        if (validaciones.validarDNI(dniVendedor) != null) {
            return "El DNI del vendedor no es válido.";
        }

        if (fechaEntrega == null) {
            return "Debe ingresar la fecha de entrega.";
        }

        if (horaEntrega == null) {
            return "Debe ingresar la hora de entrega.";
        }

        if (!fechaEntrega.esValida() || !horaEntrega.esValida()) {
            return "La fecha o la hora de entrega no es válida.";
        }

        if (fechaEntrega.enDias() < new Fecha().enDias()) {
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

            String errorDetalle = detalles[i].validarDatos();
            if (errorDetalle != null) {
                return errorDetalle;
            }
        }


        return null;
    }
    
}
