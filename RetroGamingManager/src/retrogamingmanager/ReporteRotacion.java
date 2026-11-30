package retrogamingmanager;

/**
 *
 * @author camila
 */
public class ReporteRotacion extends ReporteGerencial {
    private String[] categorias = {"Figura de Acción", "Consola Retro", "Juego de Mesa", "Sin categoría"};
    private int[] unidades = new int[categorias.length];
    private int totalVendido;

    public ReporteRotacion(GestionEstadoOrden ordenes, Fecha desde, Fecha hasta) {
        super("Rotación por categoría");
        for (int i = 0; i < ordenes.getContador(); i++) {
            OrdenVenta orden = ordenes.obtener(i);
            if (!"Finalizada".equals(orden.getEstado()) || !estaEnPeriodo(orden.getFechaFinalizacion(), desde, hasta)) {
                continue;
            }

            DetalleVenta[] detalles = orden.getInventario();
            for (int j = 0; j < detalles.length; j++) {
                DetalleVenta detalle = detalles[j];
                if (!"Juguete".equals(detalle.getTipo())) {
                    continue;
                }
                int categoria = 0;
                while (categoria < categorias.length - 1 && !categorias[categoria].equals(detalle.getCategoria())) {
                    categoria++;
                }
                unidades[categoria] += detalle.getCantidad();
                totalVendido += detalle.getCantidad();
            }
        }

    }

    public int getCantidadCategorias() {
        if (unidades[categorias.length - 1] == 0) {
            return categorias.length - 1;
        }
        return categorias.length;
    }

    public String getCategoria(int indice) {
        return categorias[indice];
    }

    public int getUnidades(int indice) {
        return unidades[indice];
    }

    public double getPorcentaje(int indice) {
        if (totalVendido == 0) {
            return 0;
        }
        return 100.0 * unidades[indice] / totalVendido;
    }
}
