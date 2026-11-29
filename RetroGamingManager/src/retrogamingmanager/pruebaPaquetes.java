/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package retrogamingmanager;


public class pruebaPaquetes {
    
    public static void main(String[] args) {

        // CREAR LAS GESTORAS
        GestionJuguetes gj = new GestionJuguetes();
        GestionServicios gs = new GestionServicios();
        GestionPaquetes gp = new GestionPaquetes(gj, gs);

        // REGISTRAR JUGUETES
        Juguete j1 = new ConsolaRetro(
                "CON-01", "Nintendo", 1985, 500, 3, "Disponible");

        Juguete j2 = new FiguraAccion(
                "FIG-01", "Batman", 1990, 200, 5, "Disponible");

        gj.registrar(j1);
        gj.registrar(j2);

        // REGISTRAR SERVICIOS
        ServicioAdicional s1 = new ServicioAdicional(
                "SER-01", "Caja acrilica", 35, 20);

        ServicioAdicional s2 = new ServicioAdicional(
                "SER-02", "Envio express", 25, 15);

        gs.registrar(s1);
        gs.registrar(s2);

        GestionClientes gc = new GestionClientes();

        GestionOrdenVenta go = new GestionOrdenVenta(
                gj, gs, gp, gc);

        PaquetePromocional paquetePrueba = new PaquetePromocional("Kit Retro Gamer", 400);

        paquetePrueba.agregarJuguete(gj.getJuguete(0));
        paquetePrueba.agregarServicio(gs.getServicio(0));

        gp.registrar(paquetePrueba);

        System.out.println(gp.getMensaje());
        
        
        VentanaNuevaOrden ventana = new VentanaNuevaOrden(gj, gs, gp, gc, go, "87654321");

        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        
        

    }
    
}
