package entregas;

public class CasosLimite {
    private CasosLimite() {
    }

    public static void ejecutarTodos() {
        funcionamientoNormalYOrdenDeReposicion();
        saldoInsuficiente();
        canalAgotado();
        codigoInexistente();
        sinMonedasParaElCambio();
        tuboDeMonedasLleno();
        cancelarAMitad();
        mayorPrimeroFalla();
    }

    private static void funcionamientoNormalYOrdenDeReposicion() {
        Pantalla.titulo("0. Funcionamiento normal y orden de reposición");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.cargarTubo(50, 5);
        maquina.cargarTubo(20, 5);
        maquina.cargarTubo(10, 5);
        maquina.reponer(33, 2, 1);
        maquina.reponer(33, 2, 2);
        maquina.insertarMoneda(200);
        maquina.seleccionar(33);
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.seleccionar(33);
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.seleccionar(33);
        maquina.imprimirCanales();
        maquina.imprimirTubos();
    }

    private static void saldoInsuficiente() {
        Pantalla.titulo("1. Saldo insuficiente");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.reponer(45, 3, 1);
        maquina.insertarMoneda(1);
        maquina.insertarMoneda(100);
        maquina.seleccionar(45);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.seleccionar(45);
    }

    private static void canalAgotado() {
        Pantalla.titulo("2. Canal agotado");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.reponer(23, 1, 1);
        maquina.reponer(33, 3, 1);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.seleccionar(23);
        maquina.insertarMoneda(100);
        maquina.seleccionar(23);
        maquina.insertarMoneda(20);
        maquina.seleccionar(33);
    }

    private static void codigoInexistente() {
        Pantalla.titulo("3. Código inexistente");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.cargarTubo(10, 2);
        maquina.reponer(23, 2, 1);
        maquina.insertarMoneda(100);
        maquina.seleccionar(99);
        maquina.seleccionar(23);
    }

    private static void sinMonedasParaElCambio() {
        Pantalla.titulo("4. Sin monedas para el cambio");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.reponer(33, 3, 1);
        maquina.imprimirTubos();
        maquina.insertarMoneda(200);
        maquina.seleccionar(33);
        maquina.cancelar();
        System.out.println("   -- con importe exacto la venta no necesita cambio --");
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.seleccionar(33);
        maquina.imprimirTubos();
    }

    private static void tuboDeMonedasLleno() {
        Pantalla.titulo("5. Tubo de monedas lleno");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.cargarTubo(200, 10);
        maquina.cargarTubo(50, 2);
        maquina.cargarTubo(20, 2);
        maquina.cargarTubo(10, 2);
        maquina.reponer(33, 3, 1);
        maquina.imprimirTubos();
        maquina.insertarMoneda(200);
        maquina.seleccionar(33);
        maquina.imprimirTubos();
    }

    private static void cancelarAMitad() {
        Pantalla.titulo("6. Cancelar a mitad de operación");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.reponer(45, 3, 1);
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(5);
        maquina.seleccionar(45);
        maquina.seleccionar(77);
        maquina.cancelar();
        maquina.cancelar();
        maquina.imprimirTubos();
    }

    private static void mayorPrimeroFalla() {
        Pantalla.titulo("2Think. La moneda mayor primero falla teniendo monedas suficientes");
        Maquina maquina = MaquinaDeLaMenos2.crear();
        maquina.cargarTubo(50, 1);
        maquina.cargarTubo(20, 3);
        maquina.reponer(45, 2, 1);
        maquina.imprimirTubos();
        maquina.insertarMoneda(200);
        maquina.seleccionar(45);
        maquina.imprimirTubos();
    }
}