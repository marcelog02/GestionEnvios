
/**
 * El stock disponible no alcanza para realizar la operación.
 */
public class StockInsuficienteException
        extends GestionEnviosException {

    public StockInsuficienteException(String codigo) {

        super("Stock insuficiente para el producto: "+ codigo);

    }

}