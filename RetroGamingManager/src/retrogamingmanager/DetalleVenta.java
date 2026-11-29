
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
        
        if (tipo == null || (!tipo.equals("Juguete") && !tipo.equals("Servicio") && !tipo.equals("Paquete"))) {
            throw new IllegalArgumentException("El tipo debe ser Juguete, Servicio o Paquete.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        if (!Double.isFinite(precioUnitario) || precioUnitario < 0) {
            throw new IllegalArgumentException("El precio no es válido.");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        this.tipo = tipo;
        this.codigo = codigo == null ? "" : codigo.trim();
        this.nombre = nombre.trim();
        this.precioUnitario = FacturacionAutomatica.redondear(precioUnitario);
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public static DetalleVenta crearJuguete(String nombre, double precioBase, int cantidad, int antiguedad, double recargoCategoria) {
        if (antiguedad < 0 || recargoCategoria < 0 || !Double.isFinite(recargoCategoria)) {
            throw new IllegalArgumentException("Antigüedad o recargo inválido.");
        }

        double precio = precioBase;

        if (antiguedad > 30) {
            precio += precioBase * recargoCategoria;
        }

        return new DetalleVenta("Juguete", nombre, precio, cantidad);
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
        return FacturacionAutomatica.redondear(precioUnitario * cantidad);
    }

}
