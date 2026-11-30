package retrogamingmanager;

/**
 *
 * @author camila
 */
public abstract class ReporteGerencial {
    protected String titulo;

    public ReporteGerencial(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean estaEnPeriodo(Fecha fecha, Fecha desde, Fecha hasta) {
        long dia = fecha.enDias();
        return dia >= desde.enDias() && dia <= hasta.enDias();
    }
}
