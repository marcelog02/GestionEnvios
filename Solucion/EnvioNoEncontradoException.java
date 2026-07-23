
/**
 * El envío solicitado no existe.
 */
public class EnvioNoEncontradoException
        extends GestionEnviosException {

    public EnvioNoEncontradoException(String codigo) {

        super("No existe el envío: " + codigo);

    }

}