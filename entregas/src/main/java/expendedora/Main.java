package expendedora;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== MÁQUINA EXPENDEDORA ===");

        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        Canal patatas = new Canal(33, 120);
        patatas.reponer(new Producto("Patatas"));
        patatas.reponer(new Producto("Patatas"));
        maquina.agregarCanal(patatas);

        Canal agua = new Canal(45, 100);
        agua.reponer(new Producto("Agua"));
        maquina.agregarCanal(agua);

        // Se prepara el monedero con monedas de distintos valores mediante
        // compras exactas. Así la máquina tendrá 1 €, 50, 20 y 10 céntimos.
        maquina.insertarMoneda(100);
        System.out.println(maquina.comprar(45)); // Venta exacta: 1,00 €.

        Canal canal50 = new Canal(70, 50);
        canal50.reponer(new Producto("Chicle"));
        maquina.agregarCanal(canal50);
        maquina.insertarMoneda(50);
        System.out.println(maquina.comprar(70));

        Canal canal20 = new Canal(71, 20);
        canal20.reponer(new Producto("Caramelo"));
        maquina.agregarCanal(canal20);
        maquina.insertarMoneda(20);
        System.out.println(maquina.comprar(71));

        Canal canal10 = new Canal(72, 10);
        canal10.reponer(new Producto("Golosina"));
        maquina.agregarCanal(canal10);
        maquina.insertarMoneda(10);
        System.out.println(maquina.comprar(72));

        System.out.println("\n1. Saldo insuficiente");
        maquina.insertarMoneda(50);
        System.out.println(maquina.comprar(33));
        System.out.println(maquina.cancelar());

        System.out.println("\n2. Canal agotado");
        MaquinaExpendedora agotada = new MaquinaExpendedora(10);
        agotada.agregarCanal(new Canal(23, 100));
        agotada.insertarMoneda(100);
        System.out.println(agotada.comprar(23));
        System.out.println(agotada.cancelar());

        System.out.println("\n3. Código inexistente");
        maquina.insertarMoneda(50);
        System.out.println(maquina.comprar(999));
        System.out.println(maquina.cancelar());

        System.out.println("\n4. Sin cambio exacto");
        MaquinaExpendedora sinCambio = new MaquinaExpendedora(10);
        Canal zumo = new Canal(12, 120);
        zumo.reponer(new Producto("Zumo"));
        sinCambio.agregarCanal(zumo);
        sinCambio.insertarMoneda(200);
        System.out.println(sinCambio.comprar(12));

        System.out.println("\n5. Tubo lleno");
        MaquinaExpendedora tuboLleno = new MaquinaExpendedora(1);
        tuboLleno.insertarMoneda(50);
        System.out.println("Primera moneda aceptada: " + tuboLleno.getSaldoInsertado() + " céntimos");
        System.out.println("Segunda moneda aceptada: " + tuboLleno.insertarMoneda(50));
        System.out.println(tuboLleno.cancelar());

        System.out.println("\n6. Cancelar a mitad de operación");
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(50);
        System.out.println(maquina.cancelar());

        System.out.println("\n7. Compra correcta con cambio");
        maquina.insertarMoneda(200);
        System.out.println(maquina.comprar(33));
    }
}
