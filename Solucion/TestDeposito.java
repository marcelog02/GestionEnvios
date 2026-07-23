import java.util.List;

class TestDeposito {
    TestDeposito(){
        System.out.println("Test PRODUCTO Abstracto");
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
        /*System.out.println("Test6");
        test6();*/
        System.out.println("Test7");
        test7();
        /*System.out.println("Test8");
        test8();*/

    }

    public void test1() {
 
        // T1: Creación de depósito correcto
        try {
            Deposito dep = new Deposito("D1", "Central", Region.REGION1);
            System.out.println(dep.getCodigo());
            System.out.println(dep.getNombre());
            System.out.println(dep.getRegion());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test2() {
        // T2: Validar región nula
        try {
            new Deposito("D2", "Norte", null);
            System.out.println("T2 FAIL: Debe lanzar excepcion");
        } catch (IllegalArgumentException e) {
            System.out.println("Region nula rechazada");
        } catch(Exception e){
            System.out.println(e);
        }
    }
    
    public void test3() {
        Producto p1 = new Informatica("P1", "PC", 500, 12);
 
        // T3: Agregar productos al depósito
        try {
            Deposito dep = new Deposito("D1", "Central", Region.REGION1);
            ItemInventario item1 = new ItemInventario(p1, 10, 2);
            dep.agregarProducto(item1);
            System.out.println(dep.cantidadProductos());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test4() {
        Producto p1 = new Informatica("P1", "PC", 500, 12);
        // T4: Buscar producto existente
        try {
            Deposito dep = new Deposito("D1", "Central", Region.REGION1);
            dep.agregarProducto(new ItemInventario(p1, 10, 2));
            ItemInventario buscado = dep.buscarProducto("P1");
            System.out.println(buscado.getProducto().getCodigo());
            System.out.println(buscado.getProducto().getDescripcion());
            System.out.println(buscado.getProducto().getPrecio());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test5() {
        // T5: Buscar producto inexistente
        try {
            Deposito dep = new Deposito("D1", "Central", Region.REGION1);
            dep.buscarProducto("NO_EXISTE");
            System.out.println("Deber lanzar ProductoNoEncontradoException");
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Excepcion ProductoNoEncontradoException");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
/*
    public void test6() {
        Producto p1 = new Informatica("P1", "PC", 500, 12);
        // T6: Eliminar producto
        try {
            Deposito dep = new Deposito("D1", "Central", Region.REGION1);
            dep.agregarProducto(new ItemInventario(p1, 10, 2));
            System.out.println(dep.cantidadProductos());
            boolean eliminado = dep.eliminarProducto("P1");
            System.out.println(dep.cantidadProductos());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
*/
    public void test7() {
        // T7: Intentar reponer stock de producto inexistente
        try {
            Deposito dep = new Deposito("D1", "Central", Region.REGION1);
            dep.reponerStock("P_INEXISTENTE", 10);
            System.out.println("Debe capturar excepion");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por reponer producto inexistente");
        } catch (Exception e){
            System.out.println(e);
        }
    }
/*
    public void test8() {
        Producto p1 = new Informatica("P1", "PC", 500, 12);
        Producto p2 = new LineaBlanca("P2", "Mouse", 300, "A");
        // T8: Generar reporte de reposición
        try {
            Deposito dep = new Deposito("D1", "Central", Region.REGION1);
            dep.agregarProducto(new ItemInventario(p1, 1, 5)); // Crítico
            dep.agregarProducto(new ItemInventario(p2, 20, 5)); // Normal
            List<ItemInventario> reporte = dep.reporteReposicion();
            System.out.println(reporte.size());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
*/
    }