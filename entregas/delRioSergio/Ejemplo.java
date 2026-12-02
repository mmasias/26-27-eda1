public class Ejemplo {

    public static void main(String[] args) {
        System.out.println("Reto 006 - Maquinas expendedoras");
        ventaNormal();
        saldoInsuficiente();
        canalAgotado();
        codigoInexistente();
        sinMonedasParaElCambio();
        tuboLleno();
        cancelarAMitad();
        cambioVoraz();
        ordenDeLaVenta();
    }

    private static void ventaNormal() {
        titulo("Venta normal: orden de reposicion y cambio");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(45, "Agua", 90);
        maquina.reponer(45, 2, "lunes");
        maquina.reponer(45, 2, "martes");
        maquina.cargarCambio(10, 3);
        nota("Canal 45 Agua 0,90 EUR: 2 repuestas el lunes y 2 el martes. Tubos: 10c x3");
        maquina.insertarMoneda(new Moneda(100));
        maquina.seleccionar(45);
        maquina.insertarMoneda(new Moneda(50));
        maquina.insertarMoneda(new Moneda(50));
        maquina.seleccionar(45);
        maquina.insertarMoneda(new Moneda(200));
        maquina.seleccionar(45);
        maquina.mostrarMonedero();
    }

    private static void saldoInsuficiente() {
        titulo("Caso 1 - Saldo insuficiente");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(33, "Patatas", 120);
        maquina.reponer(33, 3, "lunes");
        maquina.cargarCambio(20, 2);
        maquina.cargarCambio(10, 2);
        nota("Canal 33 Patatas 1,20 EUR. Tubos: 20c x2, 10c x2");
        maquina.insertarMoneda(new Moneda(50));
        maquina.seleccionar(33);
        maquina.insertarMoneda(new Moneda(100));
        maquina.seleccionar(33);
    }

    private static void canalAgotado() {
        titulo("Caso 2 - Canal agotado");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(23, "Galletas", 80);
        maquina.instalarCanal(45, "Agua", 90);
        maquina.reponer(23, 1, "lunes");
        maquina.reponer(45, 3, "lunes");
        maquina.cargarCambio(20, 2);
        maquina.cargarCambio(10, 2);
        nota("Canal 23 Galletas 0,80 EUR con 1 unidad. Canal 45 Agua 0,90 EUR. Tubos: 20c x2, 10c x2");
        maquina.insertarMoneda(new Moneda(100));
        maquina.seleccionar(23);
        maquina.insertarMoneda(new Moneda(100));
        maquina.seleccionar(23);
        maquina.seleccionar(45);
    }

    private static void codigoInexistente() {
        titulo("Caso 3 - Codigo inexistente");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(45, "Agua", 90);
        maquina.reponer(45, 3, "lunes");
        maquina.cargarCambio(10, 2);
        nota("Canal 45 Agua 0,90 EUR. Tubos: 10c x2. El canal 99 no existe");
        maquina.insertarMoneda(new Moneda(100));
        maquina.seleccionar(99);
        maquina.seleccionar(45);
    }

    private static void sinMonedasParaElCambio() {
        titulo("Caso 4 - Sin monedas para el cambio");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(33, "Patatas", 120);
        maquina.reponer(33, 3, "lunes");
        nota("Canal 33 Patatas 1,20 EUR. Tubos vacios");
        maquina.insertarMoneda(new Moneda(200));
        maquina.seleccionar(33);
        maquina.cancelar();
        maquina.insertarMoneda(new Moneda(100));
        maquina.insertarMoneda(new Moneda(20));
        maquina.seleccionar(33);
    }

    private static void tuboLleno() {
        titulo("Caso 5 - Tubo de monedas lleno");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(33, "Patatas", 120);
        maquina.reponer(33, 3, "lunes");
        maquina.cargarCambio(50, 5);
        nota("Canal 33 Patatas 1,20 EUR. Cada tubo admite 5 monedas y el de 50c ya esta lleno");
        maquina.mostrarMonedero();
        maquina.insertarMoneda(new Moneda(50));
        maquina.insertarMoneda(new Moneda(50));
        maquina.insertarMoneda(new Moneda(20));
        maquina.seleccionar(33);
        maquina.mostrarMonedero();
    }

    private static void cancelarAMitad() {
        titulo("Caso 6 - Cancelar a mitad de operacion");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(33, "Patatas", 120);
        maquina.reponer(33, 3, "lunes");
        nota("Canal 33 Patatas 1,20 EUR. Tubos vacios");
        maquina.insertarMoneda(new Moneda(50));
        maquina.insertarMoneda(new Moneda(20));
        maquina.seleccionar(33);
        maquina.cancelar();
        maquina.mostrarMonedero();
        maquina.cancelar();
    }

    private static void cambioVoraz() {
        titulo("2Think - Cambio voraz");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(12, "Zumo", 140);
        maquina.reponer(12, 3, "lunes");
        maquina.cargarCambio(50, 1);
        maquina.cargarCambio(20, 3);
        nota("Canal 12 Zumo 1,40 EUR. Tubos: 50c x1, 20c x3, ninguna de 10c ni de 5c");
        maquina.insertarMoneda(new Moneda(200));
        maquina.seleccionar(12);
        nota("El voraz coge 50c y le faltan 10c; con 20c + 20c + 20c si habia cambio");
        maquina.cancelar();
    }

    private static void ordenDeLaVenta() {
        titulo("Nota final - Primero el cambio, despues se guardan las monedas insertadas");
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(12, "Zumo", 140);
        maquina.reponer(12, 3, "lunes");
        maquina.cargarCambio(20, 3);
        nota("Canal 12 Zumo 1,40 EUR. Tubos: 20c x3, ninguna de 50c, 10c ni 5c");
        maquina.insertarMoneda(new Moneda(100));
        maquina.insertarMoneda(new Moneda(50));
        maquina.insertarMoneda(new Moneda(50));
        maquina.seleccionar(12);
        maquina.mostrarMonedero();
        nota("Si los dos 50c hubieran entrado antes en su tubo, el voraz habria cogido uno y se habria atascado");
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("== " + texto + " ==");
    }

    private static void nota(String texto) {
        System.out.println("(" + texto + ")");
    }
}
