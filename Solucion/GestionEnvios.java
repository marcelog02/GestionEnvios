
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
        envios = new ArrayList<>();
    }

    /**
     * Registra un envío.
     *
     * @return true si fue agregado.
     */
    public void registrarEnvio(Envio envio) throws EnvioDuplicadoException{
        // Implementar TODO
        if (envio==null){
            throw new IllegalArgumentException("Envío nulo");
        }

        envios.add(envio);
    }

    /**
     * Busca un envío.
     * @param codigo Codigo del envio
     * @return envío encontrado o null.
     */
    public Envio buscarEnvio(String codigo) {

        if (codigo==null){
            throw new IllegalArgumentException("Código nulo");
        }
        for (Envio envio : envios) {

            if (envio.getCodigo().equalsIgnoreCase(codigo)) {
                return envio;
            }

        }
        return null;
    }

    /**
     * Procesa un envío.
     * @param codigo Codigo del envio
     */
    public void procesarEnvio(String codigo) {

        Envio envio = buscarEnvio(codigo);

        if (envio == null) {

            throw new IllegalArgumentException("Envío inexistente.");
        }

        envio.enviar();
    }

    /**
     * Cancela un envío.
     * @param codigo Codigo del envio
     */
    public void cancelarEnvio(String codigo) {
        // Implementar TODO
        Envio envio = buscarEnvio(codigo);

        if (envio == null) {

            throw new IllegalArgumentException("Envío inexistente.");
        }

        envio.cancelar();
    }

    /**
     * Devuelve todos los envíos pendientes.
     */
    public ArrayList<Envio> listarPendientes() {

        ArrayList<Envio> lista = new ArrayList<Envio>();

        for (Envio envio : envios) {

            if (envio.getEstado() == EstadoEnvio.PENDIENTE) {

                lista.add(envio);
            }

        }

        return lista;
    }

    /**
     * Devuelve todos los envíos enviados.
     */
    public ArrayList<Envio> listarEnviados() {

        ArrayList<Envio> lista = new ArrayList<Envio>();

        for (Envio envio : envios) {

            if (envio.getEstado() == EstadoEnvio.ENVIADO) {

                lista.add(envio);
            }

        }

        return lista;
    }

    /**
     * Devuelve todos los envíos cancelados.
     */
    public ArrayList<Envio> listarCancelados() {

        ArrayList<Envio> lista = new ArrayList<Envio>();

        for (Envio envio : envios) {

            if (envio.getEstado() == EstadoEnvio.CANCELADO) {

                lista.add(envio);
            }

        }

        return lista;
    }

    public int cantidadEnvios() {
        return envios.size();
    }

    public List<Envio> getEnvios() {
        return envios;
    }

}