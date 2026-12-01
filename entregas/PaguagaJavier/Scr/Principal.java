public class Principal {
    public static void main(String[] args) {
        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        maquina.cargarMonedasEnTubo(200, 3);
        maquina.cargarMonedasEnTubo(100, 4);
        maquina.cargarMonedasEnTubo(50, 5);
        maquina.cargarMonedasEnTubo(20, 5);
        maquina.cargarMonedasEnTubo(10, 5);
        maquina.cargarMonedasEnTubo(5, 5);

        maquina.registrarCanal(11, "Agua Mineral", 100, 3);
        maquina.registrarCanal(23, "Patatas Fritas", 150, 2);
        maquina.registrarCanal(35, "Refresco Cola", 180, 4);
        maquina.registrarCanal(60, "Chicles Menta", 75, 5);

        System.out.println("=== Compra normal ===");
        maquina.insertarMoneda(200);
        maquina.obtenerTeclado().pulsarDigito(2);
        maquina.obtenerTeclado().pulsarDigito(9);
        maquina.obtenerTeclado().borrarUltimoDigito();
        maquina.obtenerTeclado().pulsarDigito(3);
        maquina.confirmarCompra();

        System.out.println("=== Reposicion y orden FIFO dentro de Pila ===");
        Canal canalAgua = maquina.buscarCanal(11);
        canalAgua.reponerUnidades(2);
        System.out.println("Unidades en canal 11 tras reponer: " + canalAgua.obtenerCantidadUnidades());

        System.out.println("=== Cancelar operacion ===");
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(50);
        maquina.cancelarOperacion();
    }
}