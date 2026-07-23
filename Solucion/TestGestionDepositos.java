
import java.util.ArrayList;

public class TestGestionDepositos {
    TestGestionDepositos(){
        System.out.println("Test Gestion deposito");
        System.out.println("Test1");
        test1();
        System.out.println("Test2");
        test2();
        System.out.println("Test3");
        test3();
        System.out.println("Test4");
        test4();
        /*System.out.println("Test5");
        test5();*/
        System.out.println("Test6");
        test6();
        System.out.println("Test7");
        test7();
        System.out.println("Test8");
        test8();

    }

    public void test1() {
        GestionDepositos gestion = new GestionDepositos();
        Deposito d1 = new Deposito("D01", "Depósito Centro", Region.REGION1);
        Deposito d2 = new Deposito("D02", "Depósito Sur", Region.REGION2);

        // T1: Agregar depósitos
        try {
            gestion.agregarDeposito(d1);
            gestion.agregarDeposito(d2);
            System.out.println("Total depositos = " + gestion.cantidadDepositos());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test2() {
        GestionDepositos gestion = new GestionDepositos();
        // T2: Validar depósito nulo
        try {
            gestion.agregarDeposito(null);
            System.out.println("Debe lanzar excepcion");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por deposito nulo");
        } catch (Exception e){
            System.out.println(e);
        }
    }

    public void test3() {
        GestionDepositos gestion = new GestionDepositos();
        Deposito d1 = new Deposito("D01", "Deposito Centro", Region.REGION1);
        Deposito d2 = new Deposito("D02", "Deposito Sur", Region.REGION2);
        // T3: Buscar depósito por código
        try {
            gestion.agregarDeposito(d1);
            gestion.agregarDeposito(d2);
            Deposito encontrado = gestion.buscarDeposito("D02");
            System.out.println(encontrado.getCodigo());
            System.out.println(encontrado.getNombre());
            System.out.println(encontrado.getRegion());
           
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test4() {
        GestionDepositos gestion = new GestionDepositos();
        Deposito d1 = new Deposito("D01", "Deposito Centro", Region.REGION1);
        Deposito d2 = new Deposito("D02", "Deposito Sur", Region.REGION2);

        // T4: Buscar depósito con código inexistente
        try {
            gestion.agregarDeposito(d1);
            gestion.agregarDeposito(d2);
            Deposito encontrado = gestion.buscarDeposito("D03");
            if (encontrado==null){
                System.out.println("No encontrado");
            }else{
                System.out.println("Error");
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
/*
    public void test5() {
        GestionDepositos gestion = new GestionDepositos();

        // T5: Buscar depósito inexistente (retorna null)
        try {
            Deposito encontrado = gestion.buscarDeposito("D99");
            System.out.println("T5 OK: Retornó null = " + (encontrado == null));
        } catch (Exception e) {
            System.out.println("T5 FAIL: " + e.getMessage());
        }
    }
*/
    public void test6() {
        GestionDepositos gestion = new GestionDepositos();
        Deposito d1 = new Deposito("D01", "Deposito Centro", Region.REGION1);
        Deposito d2 = new Deposito("D02", "Deposito Sur", Region.REGION2);
        // T6: Buscar por Región
        try {
            gestion.agregarDeposito(d1);
            gestion.agregarDeposito(d2);
            ArrayList<Deposito> region1List = gestion.buscarPorRegion(Region.REGION1);
            System.out.println(region1List.size());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test7() {
        GestionDepositos gestion = new GestionDepositos();
        Deposito d1 = new Deposito("D01", "Deposito Centro", Region.REGION1);
        Deposito d2 = new Deposito("D02", "Deposito Sur", Region.REGION2);
    // T7: Buscar por Región sin resultados
        try {
            gestion.agregarDeposito(d1);
            gestion.agregarDeposito(d2);
            ArrayList<Deposito> region4List = gestion.buscarPorRegion(Region.REGION4);
            System.out.println(region4List.size());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    

    public void test8() {
        GestionDepositos gestion = new GestionDepositos();
        // T8: Buscar por Región con parámetro nulo
        try {
            gestion.buscarPorRegion(null);
            System.out.println("Debe lanzar excepcion region nula");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por region nula");
        } catch(Exception e){
            System.out.println(e);
        }
    }
}
