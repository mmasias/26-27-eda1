package entregas.garrastazuAsier;

public class Main {

    public static void main(String[] args) {

        MaquinaExpendedora maquina = new MaquinaExpendedora();

        Producto agua = new Producto("A1", "Agua", 1.20);
        Producto refresco = new Producto("A2", "Refresco", 1.50);

        Canal canalAgua = new Canal("A1", agua, 5);
        Canal canalRefresco = new Canal("A2", refresco, 5);

        maquina.agregarCanal(canalAgua);
        maquina.agregarCanal(canalRefresco);

        System.out.println("===== REPOSICION =====");

        maquina.reponerProducto("A1", 2);
        maquina.reponerProducto("A2", 1);

        maquina.mostrarCanales();

        System.out.println("\n===== SALDO INSUFICIENTE =====");

        maquina.insertarMoneda(new Moneda(0.50));
        maquina.comprar("A1");
        maquina.cancelar();

        System.out.println("\n===== CODIGO INEXISTENTE =====");

        maquina.comprar("B9");

        System.out.println("\n===== CANCELACION =====");

        maquina.insertarMoneda(new Moneda(1.0));
        maquina.insertarMoneda(new Moneda(0.20));
        maquina.cancelar();

        System.out.println("\n===== COMPRA EXACTA =====");

        maquina.insertarMoneda(new Moneda(1.0));
        maquina.insertarMoneda(new Moneda(0.20));
        maquina.comprar("A1");

        System.out.println("\n===== CANAL VACIO =====");

        maquina.comprar("A2");
        maquina.comprar("A2");

        System.out.println("\n===== COMPRA CON CAMBIO =====");

        maquina.insertarMoneda(new Moneda(2.0));
        maquina.comprar("A1");

        System.out.println("\n===== ESTADO FINAL =====");

        maquina.mostrarCanales();
        maquina.mostrarEstadoTubos();
    }
}

