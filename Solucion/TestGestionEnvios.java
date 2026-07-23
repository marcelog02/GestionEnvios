import java.time.LocalDate;
import java.util.ArrayList;

public class TestGestionEnvios {

    // Stub para aislamiento
    private static class ProductoAux extends Producto {
        public ProductoAux(String codigo, String descripcion, double precio) {
            super(codigo, descripcion, precio);
        }

        @Override
        public String getTipo() {
            return "Informatica";
        }
    }

     TestGestionEnvios(){
        System.out.println("Test Gestion envios");
        System.out.println("Test1");
        test1();
        System.out.println("Test2");
        test2();
        System.out.println("Test3");
        test3();
        System.out.println("Test4");
        test4();
        System.out.println("Test5");
        test5();
        System.out.println("Test6");
        test6();
        System.out.println("Test7");
        test7();
        System.out.println("Test8");
        test8();

    }

    public void test1() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));

        // T1: Registrar envíos y consultar cantidad total de envios
        try {
            GestionEnvios gestion = new GestionEnvios();
            Envio e1 = new Envio("E100", prod, dep, 10, LocalDate.now());
            Envio e2 = new Envio("E200", prod, dep, 20, LocalDate.now());

            gestion.registrarEnvio(e1);
            gestion.registrarEnvio(e2);

            System.out.println(gestion.cantidadEnvios()); 
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test2() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));
        // T2: Registrar envío nulo
        try {
            GestionEnvios gestion = new GestionEnvios();
            gestion.registrarEnvio(null);
            System.out.println("Debe lanzar excepcion envio nulo");
        } catch (IllegalArgumentException e) {
            System.out.println("Captura excepcion por envio nulo");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test3() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));

        // T3: Búsqueda de envío existente (con insensibilidad a mayúsculas/minúsculas)
        try {
            GestionEnvios gestion = new GestionEnvios();
            gestion.registrarEnvio(new Envio("Env-123", prod, dep, 5, LocalDate.now()));

            Envio buscado = gestion.buscarEnvio("ENV-123");
            System.out.println(buscado.getCodigo());
            System.out.println(buscado.getEstado());
            System.out.println(buscado.getCantidad());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test4() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));
    // T4: Búsqueda de envío inexistente (debe retornar null)
        try {
            GestionEnvios gestion = new GestionEnvios();
            Envio buscado = gestion.buscarEnvio("INEXISTENTE");
            if (buscado == null) {
                System.out.println("No encontrado");
            } else {
                System.out.println("Error");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test5() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));    
        // T5: Buscar envío con código nulo
        try {
            GestionEnvios gestion = new GestionEnvios();
            gestion.buscarEnvio(null);
            System.out.println("Debe lanzar excepcion codigo nulo");
        } catch (IllegalArgumentException e) {
            System.out.println("Captura excepcion codigo nulo");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test6() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));
        // T6: Procesar envío a través de la gestión
        try {
            GestionEnvios gestion = new GestionEnvios();
            gestion.registrarEnvio(new Envio("E300", prod, dep, 15, LocalDate.now()));

            gestion.procesarEnvio("E300");
            Envio e = gestion.buscarEnvio("E300");
            
            if (e != null && e.getEstado() == EstadoEnvio.ENVIADO) {
                System.out.println(e.getEstado());
            } else {
                System.out.println("Error");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test7() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));
        // T7: Procesar envío inexistente
        try {
            GestionEnvios gestion = new GestionEnvios();
            gestion.procesarEnvio("E_NO_EXISTE");
            System.out.println("T7 FALLÓ: Debe lanzaar excepcion envio inexistente");
        } catch (IllegalArgumentException e) {
            System.out.println("Captura excepcion proceso envio inexistente");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test8() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));
        // T8: Cancelar envío a través de la gestión
        try {
            GestionEnvios gestion = new GestionEnvios();
            gestion.registrarEnvio(new Envio("E400", prod, dep, 10, LocalDate.now()));

            gestion.cancelarEnvio("E400");
            Envio e = gestion.buscarEnvio("E400");

            if (e.getEstado() == EstadoEnvio.CANCELADO) {
                System.out.println(e.getEstado());
            } else {
                System.out.println("Error");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test9() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));

        // T9: Cancelar envío inexistente
        try {
            GestionEnvios gestion = new GestionEnvios();
            gestion.cancelarEnvio("E_NO_EXISTE");
            System.out.println("Debe lanzar excepcion cancelar envio inexistente");
        } catch (IllegalArgumentException e) {
            System.out.println("Captura excepcion cancelar envio inexistente");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test10() {
        
        Producto prod = new ProductoAux("P01", "Impresora", 200.0);
        Deposito dep = new Deposito("D01", "Depósito Central", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 100, 10));

        // T10: Clasificación e independización por filtros (listarPendientes, listarEnviados, listarCancelados)
        try {
            GestionEnvios gestion = new GestionEnvios();
            
            Envio e1 = new Envio("E1", prod, dep, 5, LocalDate.now());
            Envio e2 = new Envio("E2", prod, dep, 5, LocalDate.now());
            Envio e3 = new Envio("E3", prod, dep, 5, LocalDate.now());

            gestion.registrarEnvio(e1);
            gestion.registrarEnvio(e2);
            gestion.registrarEnvio(e3);

            gestion.procesarEnvio("E2"); // Pasa a ENVIADO
            gestion.cancelarEnvio("E3"); // Pasa a CANCELADO

            ArrayList<Envio> pendientes = gestion.listarPendientes();
            ArrayList<Envio> enviados = gestion.listarEnviados();
            ArrayList<Envio> cancelados = gestion.listarCancelados();

            System.out.println(pendientes.size());
            System.out.println(enviados.size());
            System.out.println(cancelados.size());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}