public class MaquinaExpendedoraPrueba {

    private static MaquinaExpendedora preparar(int precio, int unidades) {
        MaquinaExpendedora maquina = new MaquinaExpendedora();

        Canal canal = new Canal(33, precio, "Agua");

        canal.reponer(unidades);
        maquina.agregarCanal(canal);

        return maquina;
    }

    public static void main(String[] args) {

        System.out.println("1. Saldo insuficiente");

        MaquinaExpendedora m = preparar(100, 2);

        m.insertarMoneda(50);
        m.comprar(33);

        System.out.println("Saldo restante: " + m.getSaldo());


        System.out.println("\n2. Canal agotado");

        m = preparar(100, 0);

        m.insertarMoneda(100);
        m.comprar(33);
        m.cancelarCompra();


        System.out.println("\n3. Codigo inexistente");

        m = preparar(100, 2);

        m.insertarMoneda(100);
        m.comprar(99);

        System.out.println("Saldo restante: " + m.getSaldo());


        System.out.println("\n4. Sin cambio");

        m = preparar(100, 2);

        m.insertarMoneda(200);
        m.comprar(33);


        System.out.println("\n5. Tubo lleno");

        m = preparar(100, 2);

        m.reponerMonedas(100, 10);
        m.insertarMoneda(100);
        m.comprar(33);

        System.out.println("Deposito: " + m.getDepositoAuxiliar());


        System.out.println("\n6. Cancelar");

        m = preparar(100, 2);

        m.insertarMoneda(50);
        m.insertarMoneda(20);
        m.cancelarCompra();

        System.out.println("Saldo restante: " + m.getSaldo());


        System.out.println("\n7. Cambio alternativo y orden FIFO");

        m = preparar(140, 2);

        m.reponerMonedas(50, 1);
        m.reponerMonedas(20, 6);

        m.insertarMoneda(200);
        m.comprar(33);

        m.insertarMoneda(200);
        m.comprar(33);
    }
}