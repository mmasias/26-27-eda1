public class Main {

    public static void main(String[] args) {

        System.out.println("=== RETO 006: MAQUINA EXPENDEDORA ===");

        probarSaldoInsuficiente();
        probarCanalAgotado();
        probarCodigoInexistente();
        probarSinCambioExacto();
        probarDepositoLleno();
        probarCancelacion();
        probarCambioAlternativo();

        System.out.println("\n=== TODAS LAS PRUEBAS SUPERADAS ===");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new IllegalStateException("ERROR: " + mensaje);
        }
    }

    private static void probarSaldoInsuficiente() {

        System.out.println("\n--- CASO 1: SALDO INSUFICIENTE ---");

        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        maquina.registrarCanal("A1", "Agua", 150);
        maquina.reponer("A1", 2);

        maquina.insertarMoneda(100);

        boolean compra = maquina.comprar("A1");

        comprobar(!compra, "No deberia permitir la compra");
        comprobar(maquina.getSaldo() == 100,
                  "Debe conservar el saldo introducido");

        maquina.insertarMoneda(50);

        compra = maquina.comprar("A1");

        comprobar(compra, "Deberia comprar con 150 centimos");
        comprobar(maquina.getSaldo() == 0,
                  "El saldo debe quedar a cero");

        System.out.println("CASO 1 SUPERADO");
    }

    private static void probarCanalAgotado() {

        System.out.println("\n--- CASO 2: CANAL AGOTADO ---");

        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        maquina.registrarCanal("A2", "Patatas", 100);
        maquina.reponer("A2", 1);

        maquina.insertarMoneda(100);

        comprobar(maquina.comprar("A2"),
                  "La primera compra deberia funcionar");

        maquina.insertarMoneda(100);

        boolean compra = maquina.comprar("A2");

        comprobar(!compra, "El canal deberia estar agotado");
        comprobar(maquina.getSaldo() == 100,
                  "No debe perder el dinero");

        maquina.cancelar();

        System.out.println("CASO 2 SUPERADO");
    }

    private static void probarCodigoInexistente() {

        System.out.println("\n--- CASO 3: CODIGO INEXISTENTE ---");

        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        maquina.registrarCanal("A1", "Agua", 100);
        maquina.reponer("A1", 2);

        maquina.insertarMoneda(100);

        boolean compra = maquina.comprar("Z9");

        comprobar(!compra, "No deberia aceptar un codigo inexistente");
        comprobar(maquina.getSaldo() == 100,
                  "El saldo debe mantenerse");

        maquina.cancelar();

        System.out.println("CASO 3 SUPERADO");
    }

    private static void probarSinCambioExacto() {

        System.out.println("\n--- CASO 4: SIN CAMBIO EXACTO ---");

        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        maquina.registrarCanal("A1", "Agua", 100);
        maquina.reponer("A1", 1);

        maquina.insertarMoneda(200);

        boolean compra = maquina.comprar("A1");

        comprobar(!compra, "No puede comprar sin cambio");
        comprobar(maquina.getSaldo() == 200,
                  "Debe conservar los 200 centimos");

        maquina.cancelar();

        comprobar(maquina.getSaldo() == 0,
                  "La cancelacion debe devolver el saldo");

        System.out.println("CASO 4 SUPERADO");
    }

    private static void probarDepositoLleno() {

        System.out.println("\n--- CASO 5: DEPOSITO LLENO ---");

        MaquinaExpendedora maquina = new MaquinaExpendedora(1);

        maquina.registrarCanal("A1", "Agua", 100);
        maquina.reponer("A1", 1);

        comprobar(maquina.cargarCambio(100, 1),
                  "Debe cargar una moneda inicial");

        maquina.insertarMoneda(100);

        comprobar(maquina.comprar("A1"),
                  "La compra deberia completarse");

        comprobar(maquina.consultarMonedasCambio(100) == 1,
                  "El deposito no debe superar su capacidad");

        comprobar(maquina.consultarSobrantes(100) == 1,
                  "La moneda sobrante debe quedar apartada");

        System.out.println("CASO 5 SUPERADO");
    }

    private static void probarCancelacion() {

        System.out.println("\n--- CASO 6: CANCELACION ---");

        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        maquina.insertarMoneda(100);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);

        comprobar(maquina.getSaldo() == 170,
                  "El saldo deberia ser 170");

        maquina.cancelar();

        comprobar(maquina.getSaldo() == 0,
                  "El saldo debe quedar a cero");

        System.out.println("CASO 6 SUPERADO");
    }

    private static void probarCambioAlternativo() {

        System.out.println("\n--- PRUEBA EXTRA: CAMBIO ALTERNATIVO ---");

        MaquinaExpendedora maquina = new MaquinaExpendedora(10);

        maquina.registrarCanal("A1", "Agua", 100);
        maquina.reponer("A1", 1);

        maquina.cargarCambio(50, 1);
        maquina.cargarCambio(20, 3);

        maquina.insertarMoneda(100);
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(10);

        boolean compra = maquina.comprar("A1");

        comprobar(compra, "Debe encontrar tres monedas de 20");

        comprobar(maquina.consultarMonedasCambio(20) == 0,
                  "Debe utilizar las tres monedas de 20");

        comprobar(maquina.getSaldo() == 0,
                  "El saldo final debe ser cero");

        System.out.println("PRUEBA EXTRA SUPERADA");
    }
}

