public class TestProductoAbstracto {

    // Subclase concreta auxiliar (Stub) para instanciar la clase abstracta
    private static class ProductoAux extends Producto {
        public ProductoAux(String codigo, String descripcion, double precio) {
            super(codigo, descripcion, precio);
        }

        @Override
        public String getTipo() {
            return "Producto Prueba";
        }
    }

        TestProductoAbstracto(){
        System.out.println("Test PRODUCTO Abstracto");
        System.out.println("Test1");
        test1();
 /*       System.out.println("Test2");
        test2();*/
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
        /*System.out.println("Test9");
        test9();
        System.out.println("Test10");
        test10();
*/
    }
    
        // T1: Creación correcta y consulta de getters
        public void test1(){
        try {
            Producto p = new ProductoAux("P-100", "Teclado Mecanico", 150.0);
            System.out.println(p.getCodigo()); 
            System.out.println(p.getDescripcion());
            System.out.println(p.getPrecio());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    /*
        public void test2(){
        // T2: Quitar espacios código y descripción
        try {
            Producto p = new ProductoAux("   P-101   ", "  Silla Gamer  ", 250.0);
            if (p.getCodigo().equals("P-101") && p.getDescripcion().equals("Silla Gamer")) {
                System.out.println("Ok");
            } else {
                System.out.println("No Ok");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
*/
        
        public void test3(){
        // T3: Código nulo
        try {
            new ProductoAux(null, "Descripcion Valida", 100.0);
            System.out.println("Error: Se espera excepcion");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por codigo nulo");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

        public void test4(){
        // T4: Código vacío o con espacios (isBlank)
        try {
            new ProductoAux("   ", "Descripcion Valida", 100.0);
            System.out.println("Error: Se espera excepcion por codigo en blanco");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por codigo en blanco");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
        public void test5(){
        // T5: Descripción nula
        try {
            new ProductoAux("P-102", null, 100.0);
            System.out.println("Error: Se espera excepcion por  por descripcion nula");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por descripcion nula");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

        public void test6(){    
        // T6: Descripción vacía o con espacios (isBlank)
        try {
            new ProductoAux("P-103", "", 100.0);
            System.out.println("Espera excepcion por descripcion vacia");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por descripcion vacia");
        } catch (Exception e) {
            System.out.println(e);
        }
    }


        public void test7(){
        // T7: Precio igual a cero
        try {
            new ProductoAux("P-104", "Producto Gratis", 0.0);
            System.out.println("Espera excepcion por precio igual a 0");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por precio igual a cero");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

        public void test8(){
        // T8: Precio negativo
        try {
            new ProductoAux("P-105", "Producto Negativo", -50.0);
            System.out.println("Espera excepcion por precio negativo");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion por precio negativo");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
/*
        public void test9(){    
        // T9: Invocación del método abstracto getTipo() implementado en el Stub
        try {
            Producto p = new ProductoAux("P-106", "Auriculares", 80.0);
            if (p.getTipo().equals("Producto Prueba")) {
                System.out.println(p.getTipo());
            } else {
                System.out.println("Resultado inesperado en getTipo()");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
}

    
        public void test10(){
        // T10: Verificación de la representación en texto toString()
        try {
            Producto p = new ProductoAux("P-107", "Escaner", 300.0);
            String esperado = "P-107 - Escaner";
            if (p.toString().equals(esperado)) {
                System.out.println(p.toString());
            } else {
                System.out.println("Se esperaba " + esperado + " y se obtiene " + p.toString());
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
        */
}
