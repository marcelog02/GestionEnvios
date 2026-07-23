class TestProductos {

    TestProductos(){
        System.out.println("Test PRODUCTOS");
        System.out.println("Test1");
        test1();
        System.out.println("Test2");
        test2();
        System.out.println("Test3");
        test3();
        System.out.println("Test4");
        test4();
        /*
        System.out.println("Test5");
        test5();
        System.out.println("Test6");
        test6();
        System.out.println("Test7");
        test7();
        System.out.println("Test8");
        test8();
        */ 
    }





    public void test1() {
        // T1: Creación correcta de Informática
        try {
            Informatica inf = new Informatica("P01", "Laptop", 1200.0, 12);
            System.out.println(inf.getCodigo());
            System.out.println(inf.getTipo());
            System.out.println(inf.getMesesGarantia());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test2() {
        // T2: Garantia no válidad
        try {
            Informatica inf = new Informatica("P01", "Laptop", 1200.0, 6);
            System.out.println("Debe lanzar excepcion");   
        } catch (IllegalArgumentException e) {
            System.out.println("Garantia fuera de rango");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    public void test3() {
        // T1: Creación correcta de Informática 3 parámetros
        try {
            Informatica inf = new Informatica("P01", "Laptop", 1200.0);
            System.out.println(inf.getCodigo());
            System.out.println(inf.getTipo());
            System.out.println(inf.getMesesGarantia());
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void test4() {
        // T6: Garantía negativa
        try {
            new Informatica("P05", "Monitor", 200.0, -1);
            System.out.println("Debe lanzar excepcion");
        } catch (IllegalArgumentException e) {
            System.out.println("Captura excepcion por garantia negativa");
        } catch (Exception e){
            System.out.println(e);
        }
    }

    /*
    public void test3() {
        // T3: Código nulo o vacío
        try {
            new Informatica("   ", "Teclado", 50.0, 6);
            System.out.println("Debe lanzar excepcion");
        } catch (IllegalArgumentException e) {
            System.out.println(e);
        }
    }
    
    public void test4() {
        // T4: Descripción nula o vacía
        try {
            new LineaBlanca("P03", "", 300.0, "A");
            System.out.println("T4 FAIL: Debería lanzar excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("T4 OK: Capturada excepción por descripción vacía");
        }
    }
    public void test5() {
        // T5: Precio cero o negativo
        try {
            new Informatica("P04", "Mouse", -10.0, 6);
            System.out.println("T5 FAIL: Debería lanzar excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("T5 OK: Capturada excepción por precio negativo");
        }
    }

    public void test7() {
        // T7: Clasificación energética vacía
        try {
            new LineaBlanca("P06", "Lavarropas", 500.0, "   ");
            System.out.println("T7 FAIL: Debería lanzar excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("T7 OK: Capturada excepción por clasificación nula/vacía");
        }
    }

    public void test8() {
        // T8: Formato toString()
        try {
            Informatica inf = new Informatica("P07", "Impresora", 150.0, 12);
            System.out.println("T8 OK: " + inf.toString());
        } catch (Exception e) {
            System.out.println("T8 FAIL: " + e.getMessage());
        }
    }
*/        
}