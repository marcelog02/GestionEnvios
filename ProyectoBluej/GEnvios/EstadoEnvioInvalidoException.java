
/**
 * La transición de estados no es válida.
 */
public class EstadoEnvioInvalidoException
        extends GestionEnviosException {

    public EstadoEnvioInvalidoException() {

        super("La operación no puede realizarse debido al estado actual del envío.");

    }

}