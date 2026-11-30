package retrogamingmanager;


public class JuegoMesa extends Juguete{
    
    public JuegoMesa(String codigo, String nombre, int anioFabricacion, double precioBase, int stock, String estado) {
        super(codigo, nombre, anioFabricacion, precioBase, stock, estado);
    }
    
    @Override
    public double calcularPrecioVenta() {
        if (calcularAntiguedad() > 30) {
            return precioBase + (precioBase * 0.10);
        } else {
            return precioBase;
        }
    }

    @Override
    public String getCategoria() {
        return "Juego de Mesa";
    }
    
    
}
