package retrogamingmanager;

/**
 *
 * @author grupo14
 */
public class ClasePrincipal {
    public void main() {
        ejecutarCasosDePrueba();

        GestionClientes gestionClientes = new GestionClientes();
        GestionPersonal gestionPersonal = new GestionPersonal();
        GestionJuguetes gestionJuguetes = new GestionJuguetes();
        GestionServicios gestionServicios = new GestionServicios();
        GestionPaquetes gestionPaquetes = new GestionPaquetes(gestionJuguetes, gestionServicios);
        GestionOrdenVenta gestionOrdenVenta = new GestionOrdenVenta(
                gestionJuguetes, gestionServicios, gestionPaquetes, gestionClientes);
        GestionEstadoOrden gestionEstadoOrden = new GestionEstadoOrden(gestionOrdenVenta, gestionClientes);
        
        cargarDatosDePrueba(gestionPersonal, gestionClientes);
        cargarCatalogoDePrueba(gestionJuguetes, gestionServicios, gestionPaquetes);
        new Login(gestionPersonal, gestionClientes, gestionEstadoOrden,
                gestionJuguetes, gestionServicios, gestionPaquetes).setVisible(true);
    }

    private void cargarDatosDePrueba(GestionPersonal gp, GestionClientes gc) {
        Empleados vendedor = new Empleados("22222222", "Luis", "Ramos", "vendedor", "vende123", "Vendedor");
        Empleados almacenero = new Empleados("33333333", "Rosa", "Diaz", "almacen", "alma123", "Almacenero");
        gp.registrar(new Empleados("11111111", "Ana", "Torres", "admin", "admin123", "Administrador"));
        gp.registrar(vendedor);
        gp.registrar(almacenero);

        gc.registrar(new ClienteRegular("70000001", "Carlos", "Mendoza", "987654321", "carlos@mail.com"));
        gc.registrar(new ClienteRegular("70000002", "Lucia", "Paredes", "987654322", "lucia@mail.com"));
        ClienteRegular jorge = new ClienteRegular("70000003", "Jorge", "Salas", "987654323", "jorge@mail.com");
        jorge.setComprasFinalizadas(4);
        gc.registrar(jorge);
        gc.registrar(new ClienteFrecuente("70000004", "Marta", "Rojas", "987654324", "marta@mail.com"));
    }

    private void cargarCatalogoDePrueba(GestionJuguetes juguetes, GestionServicios servicios,
            GestionPaquetes paquetes) {
        Juguete consola = new ConsolaRetro("CON-01", "Nintendo", 1985, 500, 3, "Disponible");
        Juguete figura = new FiguraAccion("FIG-01", "Batman", 1990, 200, 5, "Disponible");
        ServicioAdicional caja = new ServicioAdicional("SER-01", "Caja acrílica", 35, 20);
        ServicioAdicional envio = new ServicioAdicional("SER-02", "Envío express", 25, 15);
        juguetes.registrar(consola);
        juguetes.registrar(figura);
        servicios.registrar(caja);
        servicios.registrar(envio);

        PaquetePromocional paquete = new PaquetePromocional("Kit Retro Gamer", 400);
        paquete.agregarJuguete(consola);
        paquete.agregarServicio(caja);
        paquetes.registrar(paquete);
    }

    private void ejecutarCasosDePrueba() {
        GestionClientes clientes = new GestionClientes();
        GestionPersonal personal = new GestionPersonal();
        GestionJuguetes juguetes = new GestionJuguetes();
        GestionServicios servicios = new GestionServicios();
        GestionPaquetes paquetes = new GestionPaquetes(juguetes, servicios);
        GestionOrdenVenta ordenes = new GestionOrdenVenta(juguetes, servicios, paquetes, clientes);
        GestionEstadoOrden estados = new GestionEstadoOrden(ordenes, clientes);

        cargarDatosDePrueba(personal, clientes);
        cargarCatalogoDePrueba(juguetes, servicios, paquetes);

        Empleados vendedor = personal.buscarPorDni("22222222");
        Empleados almacenero = personal.buscarPorDni("33333333");
        Juguete consola = juguetes.buscar("CON-01");
        double precio = consola.calcularPrecioVenta();
        Fecha hoy = new Fecha();
        Hora mediodia = new Hora(12, 0);
        String dniCliente = "70000003";
        String dniVendedor = vendedor.getDNI();

        LineaDeOrden[] exceso = {
            new LineaDeOrden("Juguete", "CON-01", consola.getNombre(), precio, 4, consola.getCategoria())
        };
        LineaDeOrden[] consolaIndividual = {
            new LineaDeOrden("Juguete", "CON-01", consola.getNombre(), precio, 1, consola.getCategoria())
        };
        LineaDeOrden[] repetido = {
            consolaIndividual[0],
            new LineaDeOrden("Paquete", "Kit Retro Gamer", "Kit Retro Gamer", 400, 1, "")
        };

        System.out.println("Caso 1. Solicitar 4 consolas con stock de 3. Se espera stock insuficiente.");
        System.out.println(ordenes.crearOrden(precio * 4, hoy, mediodia, dniVendedor, dniCliente,
                exceso, "Venta", "Tienda"));

        System.out.println("Caso 2. Agregar la consola como juguete individual y tambien dentro del paquete. Se espera rechazo por repetido.");
        System.out.println(ordenes.crearOrden(precio + 400, hoy, mediodia, dniVendedor, dniCliente,
                repetido, "Venta", "Tienda"));

        System.out.println("Caso 3. Apartar para el 31 de febrero. Se espera fecha inválida.");
        System.out.println(ordenes.crearOrden(precio, new Fecha(2030, 2, 31), mediodia, dniVendedor, dniCliente,
                consolaIndividual, "Apartado", "Tienda"));

        System.out.println("Caso 4. Registrar una orden válida. Se espera el correlativo 1.");
        System.out.println(ordenes.crearOrden(precio, hoy, mediodia, dniVendedor, dniCliente,
                consolaIndividual, "Venta", "Tienda"));

        System.out.println("Caso 5. Pedir la misma consola en otra orden activa. Se espera rechazo.");
        System.out.println(ordenes.crearOrden(precio, hoy, mediodia, dniVendedor, dniCliente,
                consolaIndividual, "Venta", "Delivery"));

        System.out.println("Caso 6. Confirmar, preparar y finalizar la orden 1.");
        System.out.println(estados.confirmarAdelanto(1, vendedor));
        System.out.println(estados.verificarProducto(1, almacenero));
        System.out.println("Unidades apartadas esperadas: 1. Resultado: " + ordenes.contarJuguetesApartados("CON-01"));
        System.out.println(estados.registrarFinalizacion(1, almacenero));
        System.out.println("Stock esperado: 2. Resultado: " + consola.getStock());
        Clientes cliente = clientes.buscarPorDni(dniCliente);
        System.out.println("Tipo esperado: Coleccionista Frecuente. Resultado: " + cliente.getTipo());
    }
}
