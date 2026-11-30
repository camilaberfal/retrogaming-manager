package retrogamingmanager;


public class FiguraAccion extends Juguete{
    
    public FiguraAccion(String codigo, String nombre, int anioFabricacion, double precioBase, int stock, String estado) {
        super(codigo, nombre, anioFabricacion, precioBase, stock, estado);
    }
    
    
    @Override
    public double calcularPrecioVenta() {
        if (calcularAntiguedad() > 30) {
            return precioBase + (precioBase * 0.20);
        } else {
            return precioBase;
        }
    }

    @Override
    public String getCategoria() {
        return "Figura de Acción";
    }
    
}
