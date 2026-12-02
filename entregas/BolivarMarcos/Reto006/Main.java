package entregas.BolivarMarcos.Reto006;

public class Main {

    public static void main(String[] args) {
        ventaNormal();
        saldoInsuficiente();
        canalAgotado();
        codigoInexistente();
        sinMonedasParaCambio();
        tuboLleno();
        cancelarAMitad();
        cambioVoraz();
    }

    private static MaquinaExpendedora crearMaquina(boolean conCambio) {
        MaquinaExpendedora maquina = new MaquinaExpendedora(4);
        maquina.agregarCanal(33, "Agua", 80);
        maquina.agregarCanal(45, "Galletas", 120);
        maquina.agregarCanal(23, "Zumo", 150);
        maquina.agregarCanal(12, "Chicle", 40);
        maquina.reponer(33, 3, 1);
        maquina.reponer(45, 2, 1);
        maquina.reponer(12, 2, 1);
        if (conCambio) {
            maquina.cargarCambio(100, 2);
            maquina.cargarCambio(50, 2);
            maquina.cargarCambio(20, 2);
            maquina.cargarCambio(10, 2);
            maquina.cargarCambio(5, 2);
        }
        return maquina;
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }

    private static void ventaNormal() {
        titulo("Venta normal (lo repuesto ayer sale antes)");
        MaquinaExpendedora maquina = crearMaquina(true);
        maquina.reponer(33, 1, 2);
        maquina.insertarMoneda(100);
        maquina.seleccionar(33);
    }

    private static void saldoInsuficiente() {
        titulo("Saldo insuficiente");
        MaquinaExpendedora maquina = crearMaquina(true);
        maquina.insertarMoneda(50);
        maquina.seleccionar(45);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.seleccionar(45);
    }

    private static void canalAgotado() {
        titulo("Canal agotado");
        MaquinaExpendedora maquina = crearMaquina(true);
        maquina.insertarMoneda(200);
        maquina.seleccionar(23);
        maquina.cancelar();
    }

    private static void codigoInexistente() {
        titulo("Codigo inexistente");
        MaquinaExpendedora maquina = crearMaquina(true);
        maquina.insertarMoneda(100);
        maquina.seleccionar(99);
        maquina.seleccionar(33);
    }

    private static void sinMonedasParaCambio() {
        titulo("Sin monedas para el cambio");
        MaquinaExpendedora maquina = crearMaquina(false);
        maquina.insertarMoneda(200);
        maquina.seleccionar(33);
    }

    private static void tuboLleno() {
        titulo("Tubo de monedas lleno");
        MaquinaExpendedora maquina = crearMaquina(true);
        maquina.cargarCambio(100, 2);
        System.out.println("Monedero antes:");
        maquina.mostrarMonedero();
        maquina.insertarMoneda(100);
        maquina.seleccionar(33);
        System.out.println("Monedero despues:");
        maquina.mostrarMonedero();
    }

    private static void cancelarAMitad() {
        titulo("Cancelar a mitad de operacion");
        MaquinaExpendedora maquina = crearMaquina(true);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(10);
        maquina.insertarMoneda(3);
        maquina.cancelar();
        maquina.cancelar();
    }

    private static void cambioVoraz() {
        titulo("Cambio con la moneda mayor primero");
        MaquinaExpendedora maquina = crearMaquina(false);
        maquina.cargarCambio(50, 1);
        maquina.cargarCambio(20, 3);
        maquina.insertarMoneda(100);
        maquina.seleccionar(12);
    }
}
