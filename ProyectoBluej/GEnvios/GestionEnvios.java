
import java.util.ArrayList;
import java.util.List;
/**
 * Gestiona los envíos de la empresa.
 */
public class GestionEnvios {

    private ArrayList<Envio> envios;

    /**
     * Constructor.
     */
    public GestionEnvios() {
        // Implementar TODO

    }

    /**
     * Registra un envío.
     *
     * @return true si fue agregado.
     */
    public void registrarEnvio(Envio envio) throws EnvioDuplicadoException{
        // Implementar TODO

    }

    /**
     * Busca un envío.
     * @param codigo Codigo del envio
     * @return envío encontrado o null.
     */
    public Envio buscarEnvio(String codigo) {
        // Implementar TODO

        return null;
    }

    /**
     * Procesa un envío.
     * @param codigo Codigo del envio
     */
    public void procesarEnvio(String codigo) {
        // Implementar TODO

    }

    /**
     * Cancela un envío.
     * @param codigo Codigo del envio
     */
    public void cancelarEnvio(String codigo) {
        // Implementar TODO
    }

    /**
     * Devuelve todos los envíos pendientes.
     */
    public ArrayList<Envio> listarPendientes() {

        return null;
    }

    /**
     * Devuelve todos los envíos enviados.
     */
    public ArrayList<Envio> listarEnviados() {


        return null;
    }

    /**
     * Devuelve todos los envíos cancelados.
     */
    public ArrayList<Envio> listarCancelados() {

        return null;
    }

    public int cantidadEnvios() {
        return envios.size();
    }

    public List<Envio> getEnvios() {
        return envios;
    }

}
