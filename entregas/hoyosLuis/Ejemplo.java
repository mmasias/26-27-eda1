public class Ejemplo {

    public static void main(String[] args) {
        titulo("Montaje de la máquina");
        Maquina maquina = crearMaquina();
        maquina.mostrarTubos();

        titulo("Venta normal: sale la unidad más antigua");
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(50);
        maquina.seleccionar(33);
        maquina.mostrarTubos();

        titulo("Caso 1: saldo insuficiente");
        maquina.insertarMoneda(50);
        maquina.seleccionar(45);
        maquina.insertarMoneda(100);
        maquina.seleccionar(45);

        titulo("Caso 2: canal agotado");
        maquina.insertarMoneda(200);
        maquina.seleccionar(23);
        maquina.insertarMoneda(200);
        maquina.seleccionar(23);
        maquina.cancelar();

        titulo("Caso 3: código inexistente");
        maquina.insertarMoneda(100);
        maquina.seleccionar(99);
        maquina.insertarMoneda(20);
        maquina.seleccionar(33);

        titulo("Caso 4: sin monedas para el cambio");
        Maquina sinCambio = crearMaquinaSinCambio();
        sinCambio.mostrarTubos();
        sinCambio.insertarMoneda(200);
        sinCambio.seleccionar(33);
        sinCambio.insertarMoneda(100);
        sinCambio.insertarMoneda(10);
        sinCambio.insertarMoneda(5);
        sinCambio.seleccionar(33);
        sinCambio.mostrarTubos();

        titulo("Caso 5: tubo de monedas lleno");
        maquina.mostrarTubos();
        maquina.insertarMoneda(200);
        maquina.insertarMoneda(200);
        maquina.seleccionar(12);
        maquina.mostrarTubos();
        maquina.insertarMoneda(1);

        titulo("Caso 6: cancelar a mitad de operación");
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.cancelar();
        maquina.cancelar();

        titulo("2Think: la moneda mayor primero puede fallar");
        Maquina voraz = crearMaquinaVoraz();
        voraz.mostrarTubos();
        System.out.println("  ¿Puede dar 0,60€? " + voraz.hayCambio(60) + " (aunque 3 x 0,20€ = 0,60€)");
    }

    private static Maquina crearMaquina() {
        Maquina maquina = new Maquina();
        añadirTubos(maquina);
        maquina.cargarMonedas(200, 4);
        maquina.cargarMonedas(100, 5);
        maquina.cargarMonedas(50, 5);
        maquina.cargarMonedas(20, 10);
        maquina.cargarMonedas(10, 10);
        maquina.cargarMonedas(5, 10);

        Canal agua = new Canal(33, "Agua", 115);
        agua.reponer(2, 1);
        agua.reponer(3, 2);
        maquina.añadirCanal(agua);
        Canal cafe = new Canal(45, "Café", 120);
        cafe.reponer(5, 2);
        maquina.añadirCanal(cafe);
        Canal chocolatina = new Canal(23, "Chocolatina", 150);
        chocolatina.reponer(1, 1);
        maquina.añadirCanal(chocolatina);
        Canal bocadillo = new Canal(12, "Bocadillo", 400);
        bocadillo.reponer(3, 2);
        maquina.añadirCanal(bocadillo);
        maquina.añadirCanal(new Canal(33, "Zumo", 130));
        return maquina;
    }

    private static Maquina crearMaquinaSinCambio() {
        Maquina maquina = new Maquina();
        añadirTubos(maquina);
        Canal agua = new Canal(33, "Agua", 115);
        agua.reponer(3, 1);
        maquina.añadirCanal(agua);
        return maquina;
    }

    private static Maquina crearMaquinaVoraz() {
        Maquina maquina = new Maquina();
        añadirTubos(maquina);
        maquina.cargarMonedas(50, 1);
        maquina.cargarMonedas(20, 3);
        return maquina;
    }

    private static void añadirTubos(Maquina maquina) {
        maquina.añadirTubo(new Tubo(200, 5));
        maquina.añadirTubo(new Tubo(100, 10));
        maquina.añadirTubo(new Tubo(50, 10));
        maquina.añadirTubo(new Tubo(20, 20));
        maquina.añadirTubo(new Tubo(10, 20));
        maquina.añadirTubo(new Tubo(5, 20));
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }
}
