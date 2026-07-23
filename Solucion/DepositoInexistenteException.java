/**
 * Se produce cuando no existe un depósito.
 */
public class DepositoInexistenteException
        extends GestionEnviosException {

    public DepositoInexistenteException(String codigo) {

        super("No existe el depósito: " + codigo);

    }

}
