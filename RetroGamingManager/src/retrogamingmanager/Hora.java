package retrogamingmanager;

/**
 *
 * @author camila
 */
public class Hora {
    private int hora;
    private int minuto;

    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    boolean esValida() {
        return hora >= 0 && hora <= 23 && minuto >= 0 && minuto <= 59;
    }

    public int enMinutos() {
        return hora * 60 + minuto;
    }

    public String mostrarHora() {
        return String.format("%02d:%02d", hora, minuto);
    }
}
