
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
        super(codigo, descripcion, precio);

        if (mesesGarantia < 12 || mesesGarantia > 36) {
            throw new IllegalArgumentException("Garantia no valida.");
        }

        this.mesesGarantia = mesesGarantia;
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
        super(codigo, descripcion, precio);
        this.mesesGarantia = 12;
    }


/**
     * Retorna los meses de garantía del producto.
     *
     */
    public int getMesesGarantia() {
        // Implementar TODO
        return mesesGarantia;
    }

    @Override
    public String getTipo() {
        return "Informatica";
    }

}