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

        setCodigo(codigo);
        setNombre(nombre);

        if (region == null){
            throw new IllegalArgumentException("Región no puede ser nula.");
        }
                
        this.region = region;
        inventario = new ArrayList<ItemInventario>();
    }
    /**
     * Inicializa código.
     *
     * @param codigo Código único del depósito.
     
     */
    private void setCodigo(String codigo) {
        // Implementar TODO
        if (codigo==null || codigo.isBlank()){
            throw new IllegalArgumentException("Código nulo o vacío");
       };

        this.codigo = codigo.trim();
    }
    /**
     * Inicializa atributo nombre.
     *
     * @param nombre del depósito.
     */
    private void setNombre(String nombre) {
        // Implementar TODO
        if (nombre==null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre nulo o vacío");
        };

        this.nombre = nombre.trim();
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
        if (item == null){
            throw new IllegalArgumentException("Item nulo");
        }

        if (inventario.contains(item)) {
            return false;
        }

        return inventario.add(item);
    }

    /**
     * Busca un producto por código.
     *
     * @param codigo Código buscado.
     * @return Item encontrado o null.
     */
    public ItemInventario buscarProducto(String codigo) throws ProductoNoEncontradoException{

        if (codigo==null){
            throw new IllegalArgumentException("Código nulo");
        };

        for (ItemInventario item : inventario) {

            if (item.getProducto().getCodigo().equalsIgnoreCase(codigo)) {
                return item;
            }
        }
    
        throw new ProductoNoEncontradoException(codigo);
    }

    /**
     * Elimina un producto del inventario.
     */
    public boolean eliminarProducto(String codigo) {
        try {
            ItemInventario item = buscarProducto(codigo);

            if (item == null) {
            return false;
            }

            return inventario.remove(item);
        }catch (Exception e) {
            throw new IllegalArgumentException("Error");
    }
        
    }

    /**
     * Reduce el stock de un producto.
     * @param codigo Codigo de producto
     * @param cantidad Cantidad de unidades
     */
    public void reducirStock(String codigo,int cantidad) {
        // Implementar TODO
        try {
            ItemInventario item = buscarProducto(codigo);

            if (item == null) {
                throw new IllegalArgumentException(
                        "Producto inexistente.");
            }

            item.reducirStock(cantidad);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error");
    }
        
    }

    /**
     * Repone stock.
     * @param codigo Codigo del producto
     * @param cantidad Cantidad de unidades de producto
     */
    public void reponerStock(String codigo,int cantidad) {
        // Implementar TODO
        try {
            ItemInventario item = buscarProducto(codigo);

            if (item == null) {
                throw new IllegalArgumentException("Producto inexistente.");
            }

            item.reponerStock(cantidad);
            }catch (Exception e) {
                throw new IllegalArgumentException("Error");
    }
        
    }

    /**
     * Devuelve los productos con stock crítico.
     */
    public ArrayList<ItemInventario> reporteReposicion() {

        ArrayList<ItemInventario> lista = new ArrayList<>();

        for (ItemInventario item : inventario) {

            if (item.verificarStockCritico()) {
                lista.add(item);
            }

        }

        return lista;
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