

/**
 * Representa un producto comercializado por la empresa.
 *
 * La clase es abstracta ya que solamente pueden instanciarse
 * productos concretos.
 */
public abstract class Producto {

    private String codigo;
    private String descripcion;
    private double precio;

    /**
     * Constructor.
     *
     * @param codigo Código único del producto.
     * @param descripcion Descripción.
     * @param precio Precio de venta.
     */
    public Producto(String codigo, String descripcion, double precio) {
        // Implementar TODO
        setCodigo(codigo);
        setDescripcion(descripcion);
        setPrecio(precio);
    }

     /**
     * Set Codigo
     *
     * @param codigo Código único del producto.
     */
    private void setCodigo(String codigo) {
        // Implementar TODO
        if (codigo == null || codigo.isBlank()) { 
            throw new IllegalArgumentException("El Codigo no puede ser nulo o vacio");
        }
        
        this.codigo = codigo.trim();
    }

  /**
     * Set Descripcion.
     *
     * @param descripcion Descripción.
     */
    private void setDescripcion(String descripcion) {
        // Implementar TODO
        if (descripcion == null || descripcion.isBlank()) { 
            throw new IllegalArgumentException("La Descripcion no puede ser nula o vacia");
        }

        this.descripcion = descripcion.trim();
    }
  /**
     * Set Precio.
     *
     * @param precio Precio de venta.
     */
    private void setPrecio(double precio) {
        // Implementar TODO
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }

        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    /**
     * Devuelve el tipo concreto de producto.
     *
     * @return Tipo del producto.
     */
    public abstract String getTipo();

    @Override
    public String toString() {

        return codigo + " - " + descripcion;
    }

}
