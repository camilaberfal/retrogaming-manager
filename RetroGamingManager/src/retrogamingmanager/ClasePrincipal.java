package retrogamingmanager;

/**
 *
 * @author grupo14
 */
public class ClasePrincipal {
    public void main() {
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
        mostrarSiHayError(gp.registrar(new Empleados("11111111", "Ana", "Torres", "admin", "admin123", "Administrador")));
        mostrarSiHayError(gp.registrar(vendedor));
        mostrarSiHayError(gp.registrar(almacenero));

        mostrarSiHayError(gc.registrar(new ClienteRegular("70000001", "Carlos", "Mendoza", "987654321", "carlos@mail.com")));
        mostrarSiHayError(gc.registrar(new ClienteRegular("70000002", "Lucia", "Paredes", "987654322", "lucia@mail.com")));
        mostrarSiHayError(gc.registrar(new ClienteRegular("70000003", "Jorge", "Salas", "987654323", "jorge@mail.com")));
        mostrarSiHayError(gc.registrar(new ClienteFrecuente("70000004", "Marta", "Rojas", "987654324", "marta@mail.com")));

        // Jorge queda con 4 compras: con una más pasa a Coleccionista Frecuente
        for (int i = 0; i < 4; i++) {
            gc.registrarCompraFinalizada("70000003");
        }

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

    private void mostrarSiHayError(String error) {
        if (error != null) {
            System.out.println("Error en datos de prueba: " + error);
        }
    }
}
