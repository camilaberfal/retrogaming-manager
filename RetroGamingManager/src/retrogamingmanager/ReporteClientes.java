package retrogamingmanager;

/**
 *
 * @author camila
 */
public class ReporteClientes extends ReporteGerencial {
    private GestionClientes clientes;

    public ReporteClientes(GestionClientes clientes) {
        super("Clientes con más compras");
        this.clientes = clientes;
    }

    public Clientes[] obtenerClientesOrdenados() {
        Clientes[] ordenados = new Clientes[clientes.getContador()];
        for (int i = 0; i < ordenados.length; i++) {
            ordenados[i] = clientes.obtener(i);
        }

        for (int limite = ordenados.length - 1; limite > 0; limite--) {
            for (int i = 0; i < limite; i++) {
                Clientes primero = ordenados[i];
                Clientes segundo = ordenados[i + 1];
                if (primero.getComprasFinalizadas() < segundo.getComprasFinalizadas()) {
                    ordenados[i] = segundo;
                    ordenados[i + 1] = primero;
                }
            }
        }
        return ordenados;
    }
}
