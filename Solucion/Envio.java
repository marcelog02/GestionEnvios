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

        if (codigo == null || codigo.isBlank())
        {
            throw new IllegalArgumentException("Código no válido");
        }
        if (producto == null)
        {
            throw new IllegalArgumentException("Producto nulo");
        }
        if (depositoOrigen == null)
        {
            throw new IllegalArgumentException("Depósito nulo");
        }
        if (fecha == null)
        {
            throw new IllegalArgumentException("Fecha nula");
        }
        
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida.");
        }

        this.codigo = codigo;
        this.producto = producto;
        this.depositoOrigen = depositoOrigen;
        this.cantidad = cantidad;
        this.fecha = fecha;

        estado = EstadoEnvio.PENDIENTE;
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

        if (estado != EstadoEnvio.PENDIENTE) {

            throw new IllegalStateException("El envío ya fue procesado.");
        }

        depositoOrigen.reducirStock(producto.getCodigo(),cantidad);
        estado = EstadoEnvio.ENVIADO;
    }

    /**
     * Cancela el envío.
     */
    public void cancelar() {
        // Implementar TODO
        if (estado == EstadoEnvio.CANCELADO) {
            throw new IllegalStateException("El envío ya se encuentra cancelado.");
        }

        if (estado == EstadoEnvio.ENVIADO) {
            depositoOrigen.reponerStock(producto.getCodigo(),cantidad);
        }
        estado = EstadoEnvio.CANCELADO;
    }

    @Override
    public String toString() {

        return codigo + " - " + estado;
    }

}