
/**
 * Representa el stock de un producto dentro de un depósito.
 */
public class ItemInventario implements OperacionStock {

    private Producto producto;
    private int stock;
    private int stockMinimo;

    /**
     * Constructor.
     *
     * @param producto Producto asociado.
     * @param stock Stock inicial.
     * @param stockMinimo Stock mínimo.
     */
    public ItemInventario(Producto producto, int stock, int stockMinimo) {
        // Implementar TODO

    }

    public Producto getProducto() {
        return producto;
    }

    public int getStock() {
        return stock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }


    @Override
    /**
     * Reduce Stock de ítem de producto. 
     * 
     * @param cantidad Cantidad de unidades de producto.
     * 
     */
    public void reducirStock(int cantidad){
    // Implementar TODO

}

    @Override
    /**
     * Repone Stock de ítem de producto. 
     * 
     * @param cantidad Cantidad de unidades de producto.
     * 
     */
    public void reponerStock(int cantidad) {
        // Implementar TODO

    }

    @Override
    /**
     * Verifica si el Stock está por debajo del Stock mínimo de producto. 
     * 
     * @param cantidad Cantidad de unidades de producto.
     * @return True o False
     */
    public boolean verificarStockCritico() {
        // Implementar TODO

    }

    @Override
    public String toString() {

        return producto.getDescripcion() + " (" + stock + ")";
    }
    
}
