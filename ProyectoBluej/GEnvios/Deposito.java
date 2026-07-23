import java.util.ArrayList;
import java.util.List;

/**
 * Representa un depósito de productos.
 *
 * Cada depósito administra su propio inventario.
 */
public class Deposito {

    private String codigo;
    private String nombre;
    private Region region;

    private ArrayList<ItemInventario> inventario;

    /**
     * Constructor.
     *
     * @param codigo Código del depósito.
     * @param nombre Nombre.
     * @param region Región.
     */
    public Deposito(String codigo,
                    String nombre,
                    Region region) {
        //Implementar TODO

    }
    /**
     * Inicializa código.
     *
     * @param codigo Código único del depósito.
     
     */
    private void setCodigo(String codigo) {
        // Implementar TODO

    }
    /**
     * Inicializa atributo nombre.
     *
     * @param nombre del depósito.
     */
    private void setNombre(String nombre) {
        // Implementar TODO

    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Region getRegion() {
        return region;
    }

    /**
     * Devuelve una vista no modificable del inventario.
     */
    public List<ItemInventario> getInventario() {

        return inventario;
    }

    /**
     * Agrega un producto al inventario.
     * @param item ítem del enventario de producto
     * @return true si fue agregado.
     */
    public boolean agregarProducto(ItemInventario item) {
        // Implementar TODO

    }

    /**
     * Busca un producto por código.
     *
     * @param codigo Código buscado.
     * @return Item encontrado o null.
     */
    public ItemInventario buscarProducto(String codigo) throws ProductoNoEncontradoException{
        // Implementar TODO
    }

    /**
     * Elimina un producto del inventario.
     */
    public boolean eliminarProducto(String codigo) {
        return false;
    }
        
    }

    /**
     * Reduce el stock de un producto.
     * @param codigo Codigo de producto
     * @param cantidad Cantidad de unidades
     */
    public void reducirStock(String codigo,int cantidad) {
        // Implementar TODO

        
    }

    /**
     * Repone stock.
     * @param codigo Codigo del producto
     * @param cantidad Cantidad de unidades de producto
     */
    public void reponerStock(String codigo,int cantidad) {
        // Implementar TODO

    }

    /**
     * Devuelve los productos con stock crítico.
     */
    public ArrayList<ItemInventario> reporteReposicion() {


        return null;
    }

    /**
     * Cantidad de productos distintos.
     */
    public int cantidadProductos() {

        return inventario.size();
    }

    @Override
    public String toString() {

        return codigo + " - " + nombre;
    }

}
