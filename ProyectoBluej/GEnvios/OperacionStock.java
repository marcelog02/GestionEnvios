
/**
 * Define las operaciones básicas que puede realizar un elemento
 * que administra stock.
 *
 * @author Ingeniería en Computación
 */
public interface OperacionStock {

    /**
     * Reduce el stock disponible.
     *
     * @param cantidad Cantidad a descontar.
     */
    void reducirStock(int cantidad);

    /**
     * Incrementa el stock disponible.
     *
     * @param cantidad Cantidad a agregar.
     */
    void reponerStock(int cantidad);

    /**
     * Determina si el stock se encuentra por debajo del mínimo.
     *
     * @return true si el stock es crítico.
     */
    boolean verificarStockCritico();
}