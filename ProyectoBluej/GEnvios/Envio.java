import java.time.LocalDate;

/**
 * Representa un envío de productos.
 */
public class Envio {

    private String codigo;
    private Producto producto;
    private Deposito depositoOrigen;
    private int cantidad;
    private LocalDate fecha;
    private EstadoEnvio estado;

    /**
     * Constructor.
     * @param codigo Codigo del envio
     * @param producto Produto a enviar
     * @param depositoOrigen Deposito de donde se envia el producto
     * @param cantidad Cantidad de unidades para enviar
     * @param fecha Fecha del envio
     */
    public Envio(String codigo,
                 Producto producto,
                 Deposito depositoOrigen,
                 int cantidad,
                 LocalDate fecha) {
        // Implementar TODO


    }

    public String getCodigo() {
        return codigo;
    }

    public Producto getProducto() {
        return producto;
    }

    public Deposito getDepositoOrigen() {
        return depositoOrigen;
    }

    public int getCantidad() {
        return cantidad;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public EstadoEnvio getEstado() {
        return estado;
    }

    /**
     * Procesa el envío.
     */
    public void enviar() {
        // Implementar TODO


    }

    /**
     * Cancela el envío.
     */
    public void cancelar() {
        // Implementar TODO

    }

    @Override
    public String toString() {

        return codigo + " - " + estado;
    }

}
