
import java.time.LocalDate;

public class TestEnvio {

    // Clase Auxiliar
    private static class ProductoAux extends Producto {
        public ProductoAux(String codigo, String descripcion, double precio) {
            super(codigo, descripcion, precio);
        }

        @Override
        public String getTipo() {
            return "ProductoStub";
        }
    }

    TestEnvio(){
        System.out.println("Test Envio");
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
        System.out.println("Test7");
        test9();
        System.out.println("Test8");
        test10();

    }




    public void test1() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));

        // T1: Creación correcta de envío y estado inicial PENDIENTE
        try {
            Envio envio = new Envio("E01", prod, dep, 10, LocalDate.now());
            System.out.println(envio.getCodigo());
            System.out.println(envio.getEstado());
            System.out.println(envio.getCantidad());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test2() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));

        // T2: Código nulo o en blanco
        try {
            Envio env = new Envio("   ", prod, dep, 5, LocalDate.now());
            System.out.println("Debe lanza excepcion por codigo nulo");
        } catch (IllegalArgumentException e) {
            System.out.println("Captura IllegalArgumentException por codigo nulo");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test3() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));
        // T3: Producto nulo
        try {
            Envio env = new Envio("E02", null, dep, 5, LocalDate.now());
            System.out.println("Debe lanzar excepcion por producto nulo");
        } catch (IllegalArgumentException e) {
            System.out.println("Capturada excepcion por producto nulo");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test4() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));

        // T4: Depósito origen nulo
        try {
            Envio env = new Envio("E03", prod, null, 5, LocalDate.now());
            System.out.println("Debería lanzar excepcion por deposito nulo");
        } catch (IllegalArgumentException e) {
            System.out.println("Capturada excepcion por deposito nulo");
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public void test5() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));
        // T5: Cantidad <= 0
        try {
            Envio env = new Envio("E04", prod, dep, 0, LocalDate.now());
            System.out.println("Debe lanzar excepcion por cantidad cero o negativa");
        } catch (IllegalArgumentException e) {
            System.out.println("Capturada excepcion por cantidad <= 0");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test6() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        // T6: Ejecución de enviar() -> pasa a ENVIADO y reduce stock en depósito
        try {
            Deposito depTest = new Deposito("D02", "Depósito Centro", Region.REGION1);
            depTest.agregarProducto(new ItemInventario(prod, 20, 5));
            Envio envio = new Envio("E05", prod, depTest, 5, LocalDate.now());
            ItemInventario item = depTest.buscarProducto("P01");
            System.out.println(envio.getEstado());
            System.out.println(item.getStock());
            
            envio.enviar();

            ItemInventario item2 = depTest.buscarProducto("P01");
            System.out.println(envio.getEstado());
            System.out.println(item2.getStock());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test7() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));
        // T7: Re-enviar un envío que ya no está PENDIENTE
        try {
            Envio envio = new Envio("E06", prod, dep, 5, LocalDate.now());
            envio.enviar();
            envio.enviar(); // Segundo intento
            System.out.println("Debe lanzar excepcion reenvio");
        } catch (IllegalStateException e) {
            System.out.println("Captura excepcion reenvio");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test8() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));
        // T8: Cancelar un envío PENDIENTE (pasa a CANCELADO sin alterar stock previo)
        try {
            Envio envio = new Envio("E07", prod, dep, 5, LocalDate.now());
            ItemInventario item = dep.buscarProducto("P01");
            System.out.println(envio.getEstado());
            System.out.println(item.getStock());  
            envio.cancelar();
            ItemInventario item2 = dep.buscarProducto("P01");
            System.out.println(envio.getEstado());
            System.out.println(item2.getStock());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test9() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));
        // T9: Cancelar un envío ENVIADO (pasa a CANCELADO y repone stock en depósito)
        try {
            Deposito depTest = new Deposito("D03", "Depósito Oeste", Region.REGION1);
            depTest.agregarProducto(new ItemInventario(prod, 20, 5));
            Envio envio = new Envio("E08", prod, depTest, 5, LocalDate.now());

            envio.enviar(); // Stock baja a 15
            envio.cancelar(); // Stock debe volver a 20

            ItemInventario item = depTest.buscarProducto("P01");
            System.out.println(envio.getEstado());
            System.out.println(item.getStock());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test10() {
        // Setup base para las pruebas
        Producto prod = new ProductoAux("P01", "Teclado", 100.0);
        Deposito dep = new Deposito("D01", "Depósito Norte", Region.REGION1);
        dep.agregarProducto(new ItemInventario(prod, 50, 5));
        // T10: Cancelar un envío ya CANCELADO
        try {
            Envio envio = new Envio("E09", prod, dep, 5, LocalDate.now());
            envio.cancelar();
            envio.cancelar(); // Segundo intento
            System.out.println("Debe lanzar excepcion recancelar");
        } catch (IllegalStateException e) {
            System.out.println("Capturada excepcion recancelar");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}