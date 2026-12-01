public class Main {
    public static void main(String[] args) {
        MaquinaExpendedora maquina = new MaquinaExpendedora(5);

        maquina.cargarTubo(100, 2);
        maquina.cargarTubo(50, 3);
        maquina.cargarTubo(20, 4);
        maquina.cargarTubo(10, 4);

        Canal canal33 = new Canal(33, 130);
        canal33.reponer(new Producto("Agua 50cl", "repuesta ayer"));
        canal33.reponer(new Producto("Agua 50cl", "repuesta hoy"));
        maquina.agregarCanal(canal33);

        System.out.println("=== Prueba básica del núcleo ===");
        maquina.mostrarEstadoMonedero();
        maquina.insertarMoneda(200);
        maquina.seleccionarCanal(33);
        maquina.mostrarEstadoMonedero();
    }
}