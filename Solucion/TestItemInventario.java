

public class TestItemInventario {

 TestItemInventario(){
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
        System.out.println("Test6");
        test6();
        System.out.println("Test7");
        test7();
        System.out.println("Test8");
        test8();

    }


    public void test1() {
        Producto p = new Informatica("P01", "Notebook", 1000.0, 12);
        // T1: Creación válida de ItemInventario
        try {
            ItemInventario item = new ItemInventario(p, 10, 2);
            System.out.println(item.getProducto());
            System.out.println(item.getStock());
            System.out.println(item.getStockMinimo());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test2() {
        //Producto p = new Informatica("P01", "Notebook", 1000.0, 12);

        // T2: Validar Producto Nulo
        try {
            new ItemInventario(null, 10, 2);
            System.out.println("Debe lanzar excepcion por producto nulo");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion lanzada por producto nulo");
        }
    }

    public void test3() {
        Producto p = new Informatica("P01", "Notebook", 1000.0, 12);

        // T3: Validar Stock Inicial Negativo
        try {
            new ItemInventario(p, -5, 2);
            System.out.println("Debe lanzar excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion lanzada por stock negativo");
        }
    }

    public void test4() {
        Producto p = new Informatica("P01", "Notebook", 1000.0, 12);

        // T4: Reponer stock correctamente
        try {
            ItemInventario item = new ItemInventario(p, 10, 2);
            System.out.println(item.getStock());
            item.reponerStock(5);
            System.out.println(item.getStock());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test5() {
        Producto p = new Informatica("P01", "Notebook", 1000.0, 12);

        // T5: Reducir stock correctamente
        try {
            ItemInventario item = new ItemInventario(p, 10, 2);
            System.out.println(item.getStock());
            item.reducirStock(4);
            System.out.println(item.getStock());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test6() {
        Producto p = new Informatica("P01", "Notebook", 1000.0, 12);
        ItemInventario item = new ItemInventario(p, 5, 2);

        // T6: Reducir stock por encima de lo disponible
        try {
            item.reducirStock(10);
            System.out.println("Espera excepcion por falta de stock");
        } catch (IllegalArgumentException e) {
            System.out.println("Reduccion mayor que stock detectada");
            System.out.println(item.getStock());
        }
    }

    public void test7() {
        Producto p = new Informatica("P01", "Notebook", 1000.0, 12);

        // T7: Verificar stock crítico cuando stock <= stockMinimo
        try {
            ItemInventario item = new ItemInventario(p, 2, 2);
            System.out.println(item.verificarStockCritico());
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public void test8() {
        Producto p = new Informatica("P01", "Notebook", 1000.0, 12);


        // T8: Reponer cantidad cero o negativa
        try {
            ItemInventario item = new ItemInventario(p, 10, 2);
            item.reponerStock(0);
            System.out.println("Espera excepcion por cantidad invalida");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por cantidad de reposicion <= 0");
        } catch (Exception e){
            System.out.println(e);
        }
    }
}