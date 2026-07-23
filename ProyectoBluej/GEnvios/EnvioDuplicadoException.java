
/**
 * El envío ya existe.
 */
public class EnvioDuplicadoException
        extends GestionEnviosException {

    public EnvioDuplicadoException(String codigo) {

        super("Ya existe un envío con código: "
                + codigo);

    }

}
