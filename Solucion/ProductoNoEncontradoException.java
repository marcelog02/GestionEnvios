
/**
 * Se produce cuando un producto no existe.
 */
public class ProductoNoEncontradoException
        extends GestionEnviosException {

    public ProductoNoEncontradoException(String codigo) {

        super("No existe el producto: " + codigo);

    }

}