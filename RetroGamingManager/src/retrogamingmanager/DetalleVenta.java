
package retrogamingmanager;

public class DetalleVenta {
    
    private String tipo;
    private String codigo;
    private String nombre;
    private double precioUnitario;
    private int cantidad;
    private String categoria;

    public DetalleVenta(String tipo, String nombre, double precioUnitario, int cantidad) {
        this(tipo, "", nombre, precioUnitario, cantidad, "Sin categoría");
    }

    public DetalleVenta(String tipo, String nombre, double precioUnitario, int cantidad, String categoria) {
        this(tipo, "", nombre, precioUnitario, cantidad, categoria);
    }

    public DetalleVenta(String tipo, String codigo, String nombre, double precioUnitario, int cantidad, String categoria) {
        
        this.tipo = tipo;
        this.codigo = "";
        if (codigo != null) {
            this.codigo = codigo;
        }
        this.nombre = "";
        if (nombre != null) {
            this.nombre = nombre;
        }
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    String validarDatos() {
        if (!"Juguete".equals(tipo) && !"Servicio".equals(tipo) && !"Paquete".equals(tipo)) {
            return "El tipo debe ser Juguete, Servicio o Paquete.";
        }
        if (nombre.length() == 0) {
            return "El nombre del producto es obligatorio.";
        }

        if (cantidad <= 0) {
            return "La cantidad debe ser mayor a cero.";
        }
        return null;
    }

    public String getTipo() {
        return tipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getImporte() {
        return precioUnitario * cantidad;
    }

}
