
/**
 * Representa un producto de línea blanca.
 */
public class LineaBlanca extends Producto {

    private String clasificacionEnergetica;

    public LineaBlanca(String codigo,
                       String descripcion,
                       double precio,
                       String clasificacionEnergetica) {

        super(codigo, descripcion, precio);

        if (clasificacionEnergetica==null || clasificacionEnergetica.isBlank()){
            throw new IllegalArgumentException("Clasificacion invalida."); 
        };

        this.clasificacionEnergetica = clasificacionEnergetica.trim();
    }

    public String getClasificacionEnergetica() {
        return clasificacionEnergetica;
    }

    @Override
    public String getTipo() {
        return "Linea Blanca";
    }

}