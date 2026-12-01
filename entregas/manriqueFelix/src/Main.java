public class Main {
    public static void main(String[] args) {
        MaquinaExpendedora maquina = new MaquinaExpendedora(2);

        maquina.cargarTubo(200, 2); 
        maquina.cargarTubo(100, 1);
        maquina.cargarTubo(50, 2);
        maquina.cargarTubo(20, 2);
        maquina.cargarTubo(10, 2);

        Canal canal33 = new Canal(33, 130);
        canal33.reponer(new Producto("Agua 50cl", "repuesta ayer"));
        canal33.reponer(new Producto("Agua 50cl", "repuesta hoy"));

        Canal canal45 = new Canal(45, 150);
        canal45.reponer(new Producto("Patatas", "lote 1"));

        Canal canal23 = new Canal(23, 100); 

        maquina.agregarCanal(canal33);
        maquina.agregarCanal(canal45);
        maquina.agregarCanal(canal23);

        System.out.println("=== Estado inicial ===");
        maquina.mostrarEstadoMonedero();

        System.out.println("\n--- CASO 1: Saldo insuficiente ---");
        maquina.insertarMoneda(100);
        maquina.seleccionarCanal(33);
        maquina.insertarMoneda(50);
        maquina.seleccionarCanal(33); 

        System.out.println("\n--- CASO 2: Canal agotado ---");
        maquina.insertarMoneda(100);
        maquina.seleccionarCanal(23); 
        maquina.cancelar();

        System.out.println("\n--- CASO 3: Código inexistente ---");
        maquina.insertarMoneda(50);
        maquina.seleccionarCanal(99);
        maquina.cancelar();

        System.out.println("\n--- CASO 4: Tubo de monedas lleno ---");
        maquina.insertarMoneda(200);
        maquina.seleccionarCanal(45); 
        maquina.mostrarEstadoMonedero();

        System.out.println("\n--- CASO 5: Sin monedas para el cambio ---");

        MaquinaExpendedora maquinaSinCambio = new MaquinaExpendedora(2);
        Canal canal10 = new Canal(10, 120);
        canal10.reponer(new Producto("Zumo", "lote 1"));
        maquinaSinCambio.agregarCanal(canal10);
        maquinaSinCambio.cargarTubo(50, 1); 
        maquinaSinCambio.insertarMoneda(200);
        maquinaSinCambio.seleccionarCanal(10);

        System.out.println("\n--- CASO 6: Cancelar a mitad de operación ---");
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(10);
        maquina.cancelar();
    }
}