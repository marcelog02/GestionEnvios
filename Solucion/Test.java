public class Test {
        public static void main(String[] args) {
       
        // Test Informatica
        System.out.println("=======================");
        System.out.println("Test Producto Abstracto");
        System.out.println("=======================");
        TestProductoAbstracto tpa = new TestProductoAbstracto(); 
     
        // Test Informatica
        System.out.println("=======================");
        System.out.println("Test Productos");
        System.out.println("=======================");
        TestProductos tp = new TestProductos(); 

        // Test Item Inventario
        System.out.println("=======================");
        System.out.println("Test Item Inventario");
        System.out.println("=======================");
        TestItemInventario ii = new TestItemInventario(); 

        System.out.println("=======================");
        System.out.println("Test Deposito");
        System.out.println("=======================");
        TestDeposito d = new TestDeposito(); 

        System.out.println("=======================");
        System.out.println("Test Gestion Depositos");
        System.out.println("=======================");
        TestGestionDepositos gd = new TestGestionDepositos();

        System.out.println("=======================");
        System.out.println("Test Envio");
        System.out.println("=======================");
        TestEnvio e = new TestEnvio(); 

        System.out.println("=======================");
        System.out.println("Test Gestion Envios");
        System.out.println("=======================");
        TestGestionEnvios ge = new TestGestionEnvios();

    }

}
