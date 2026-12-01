
package entregas.huidobroMarcos;

public class Main {

    // Crear una maquina para cada prueba
    public static Maquina crearMaquina(
        int precio, int unidades) {

        Maquina maquina = new Maquina();

        Canal canal = new Canal(
            33, "Coca-Cola", precio
        );

        canal.reponer(unidades);

        maquina.agregarCanal(canal);

        return maquina;
    }

    public static void main(String[] args) {

        // CASO 1: SALDO INSUFICIENTE

        System.out.println(
            "\n=== CASO 1: SALDO INSUFICIENTE ==="
        );

        Maquina m1 = crearMaquina(150, 5);

        m1.insertarMoneda(100);
        m1.comprar(33);

        System.out.println("Introduciendo mas dinero...");

        m1.insertarMoneda(50);
        m1.comprar(33);


        // CASO 2: CANAL AGOTADO

        System.out.println(
            "\n=== CASO 2: CANAL AGOTADO ==="
        );

        Maquina m2 = crearMaquina(150, 0);

        m2.insertarMoneda(200);
        m2.comprar(33);

        m2.cancelar();


        // CASO 3: CODIGO INEXISTENTE

        System.out.println(
            "\n=== CASO 3: CODIGO INEXISTENTE ==="
        );

        Maquina m3 = crearMaquina(150, 5);

        m3.insertarMoneda(50);
        m3.comprar(99);

        System.out.println(
            "Saldo conservado: " + m3.getSaldo()
        );

        m3.cancelar();


        // CASO 4: SIN MONEDAS PARA EL CAMBIO

        System.out.println(
            "\n=== CASO 4: SIN CAMBIO ==="
        );

        Maquina m4 = crearMaquina(150, 5);

        m4.insertarMoneda(200);
        m4.comprar(33);


        // CASO 5: TUBO DE MONEDAS LLENO

        System.out.println(
            "\n=== CASO 5: TUBO LLENO ==="
        );

        Maquina m5 = crearMaquina(5, 5);

        m5.reponerMonedas(5, 20);

        m5.insertarMoneda(5);
        m5.comprar(33);


        // CASO 6: CANCELAR UNA OPERACION

        System.out.println(
            "\n=== CASO 6: CANCELAR ==="
        );

        Maquina m6 = crearMaquina(150, 5);

        m6.insertarMoneda(100);
        m6.insertarMoneda(50);

        m6.cancelar();

        System.out.println(
            "Saldo final: " + m6.getSaldo()
        );
    }
}
