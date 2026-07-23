
/**
 * Representa un producto de informática.
 */
public class Informatica extends Producto {

    private int mesesGarantia;

    /**
     * Constructor.
     *
     * @param codigo Código único del producto.
     * @param descripcion Descripción.
     * @param precio Precio de venta.
     * @param mesesGarantia Meses de garantia
     */
    public Informatica(String codigo, String descripcion, double precio, int mesesGarantia) {
        // Implementar TODO

    }

    /**
     * Constructor. 
     * Meses Garantía se asume por defecto 12
     *
     * @param codigo Código único del producto.
     * @param descripcion Descripción.
     * @param precio Precio de venta.
     * 
     */
    public Informatica(String codigo, String descripcion, double precio) {
        // Implementar TODO

    }


/**
     * Retorna los meses de garantía del producto.
     *
     */
    public int getMesesGarantia() {
        // Implementar TODO

    }

    @Override
    public String getTipo() {
        return "Informatica";
    }

}
