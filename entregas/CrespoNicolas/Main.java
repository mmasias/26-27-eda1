public class Main {
    public static void main(String[] args) {
        MaquinaExpendedora maquina = new MaquinaExpendedora(2);

        Canal c33 = new Canal(33, 120);
        c33.reponer(new Producto("Agua", "Lote Ayer"));
        c33.reponer(new Producto("Agua", "Lote Hoy"));
        maquina.agregarCanal(c33);

        Canal c45 = new Canal(45, 100);
        maquina.agregarCanal(c45);

        maquina.cargarCambioInicial(50, 1);
        maquina.cargarCambioInicial(20, 1);

        System.out.println("--- 1. CÓDIGO INEXISTENTE Y SALDO INSUFICIENTE ---");
        maquina.insertarMoneda(100);
        maquina.seleccionarProducto(99);
        maquina.seleccionarProducto(33);

        System.out.println("\n--- 2. SIN CAMBIO DISPONIBLE ---");
        maquina.insertarMoneda(50);
        maquina.seleccionarProducto(33);

        System.out.println("\n--- 3. CANCELAR A MITAD DE OPERACIÓN ---");
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.cancelar();

        System.out.println("\n--- 4. COMPRA EXITOSA (FIFO) Y TUBO LLENO ---");
        maquina.cargarCambioInicial(100, 2);
        maquina.insertarMoneda(100);
        maquina.insertarMoneda(20);
        maquina.seleccionarProducto(33);

        System.out.println("\n--- 5. CANAL AGOTADO ---");
        maquina.insertarMoneda(100);
        maquina.seleccionarProducto(45);
        maquina.cancelar();
    }
}
