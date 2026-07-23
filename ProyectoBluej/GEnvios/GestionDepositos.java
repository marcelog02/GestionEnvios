
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona los depósitos de la empresa.
 */
public class GestionDepositos {

    private ArrayList<Deposito> depositos;

    /**
     * Constructor.
     */
    public GestionDepositos() {

        depositos = new ArrayList<Deposito>();
    }

    /**
     * Agrega un depósito.
     * @param deposito Indica deposito de origen
     * @return true si fue agregado.
     */
    public boolean agregarDeposito(Deposito deposito) {
        // Implementar TODO
        return false
    }

    /**
     * Busca un depósito por código.
     * @param codigo Codigo de deposito
     * @return depósito encontrado o null.
     */ 
    public Deposito buscarDeposito(String codigo) throws DepositoInexistenteException{
        // Implementar TODO

        return null;
    }

    /**
     * Devuelve todos los depósitos de una región.
     * 
     * @param region Region a la que pertenece el deposito
     * @return ArrayList de depositos
     */
    public ArrayList<Deposito> buscarPorRegion(Region region) {


        return null;
    }

    /**
     * Devuelve una vista no modificable.
     */
    public List<Deposito> getDepositos() {
        return depositos;
    }

    /**
     * Cantidad de depósitos registrados.
     */
    public int cantidadDepositos() {
        return depositos.size();
    }

}
