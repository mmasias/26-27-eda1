public class PruebaMaquinaExpendedora {

    public static void main(String[] args) {
        MaquinaExpendedora maquina = new MaquinaExpendedora(10);
        maquina.agregarCanal(new Canal(33, "Agua", 100));
        maquina.agregarCanal(new Canal(45, "Patatas", 120));
        maquina.agregarCanal(new Canal(23, "Chocolatina", 90));
        maquina.reponerCanal(33, 1, 2);
        maquina.reponerCanal(33, 2, 2);
        maquina.reponerCanal(45, 1, 2);
        maquina.reponerTubo(100, 5);
        maquina.reponerTubo(50, 5);
        maquina.reponerTubo(20, 5);
        maquina.reponerTubo(10, 5);
        maquina.reponerTubo(5, 10);

        titulo("Venta normal y orden FIFO de reposicion (dia 1 antes que dia 2)");
        maquina.insertarMoneda(200);
        maquina.seleccionarCanal(33);
        maquina.insertarMoneda(100);
        maquina.seleccionarCanal(33);
        maquina.insertarMoneda(100);
        maquina.seleccionarCanal(33);

        titulo("Prueba 1: Saldo insuficiente");
        maquina.insertarMoneda(50);
        maquina.seleccionarCanal(33);
        maquina.insertarMoneda(50);
        maquina.seleccionarCanal(33);

        titulo("Prueba 2: Canal agotado");
        maquina.insertarMoneda(100);
        maquina.seleccionarCanal(23);
        maquina.cancelar();

        titulo("Prueba 3: Codigo inexistente (el saldo se conserva)");
        maquina.insertarMoneda(100);
        maquina.seleccionarCanal(99);
        maquina.insertarMoneda(20);
        maquina.seleccionarCanal(45);

        titulo("Prueba 4: Sin monedas para el cambio");
        MaquinaExpendedora sinCambio = new MaquinaExpendedora(10);
        sinCambio.agregarCanal(new Canal(11, "Zumo", 100));
        sinCambio.reponerCanal(11, 1, 3);
        sinCambio.insertarMoneda(200);
        sinCambio.seleccionarCanal(11);

        titulo("Prueba 5: Tubo lleno -> caja de sobrantes (y no se usa para cambio)");
        MaquinaExpendedora tuboLleno = new MaquinaExpendedora(1);
        tuboLleno.agregarCanal(new Canal(50, "Bocadillo", 100));
        tuboLleno.reponerCanal(50, 1, 5);
        tuboLleno.reponerTubo(100, 1);
        tuboLleno.insertarMoneda(100);
        tuboLleno.seleccionarCanal(50);
        tuboLleno.insertarMoneda(200);
        tuboLleno.insertarMoneda(100);
        tuboLleno.seleccionarCanal(50);

        titulo("Prueba 6: Cancelar a mitad de operacion (y moneda no valida)");
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(1);
        maquina.insertarMoneda(100);
        maquina.cancelar();

        titulo("Prueba 7 (2Think): cambio exacto de 80 cts con 1x50 y 4x20");
        MaquinaExpendedora maquina2Think = new MaquinaExpendedora(10);
        maquina2Think.agregarCanal(new Canal(70, "Cafe", 120));
        maquina2Think.reponerCanal(70, 1, 3);
        maquina2Think.reponerTubo(50, 1);
        maquina2Think.reponerTubo(20, 4);
        maquina2Think.insertarMoneda(200);
        maquina2Think.seleccionarCanal(70);

        titulo("Prueba 8 (2Think): prioridad a monedas grandes (50 cts con 1x50 y 10x5)");
        MaquinaExpendedora prioridadGrandes = new MaquinaExpendedora(10);
        prioridadGrandes.agregarCanal(new Canal(71, "Te", 50));
        prioridadGrandes.reponerCanal(71, 1, 2);
        prioridadGrandes.reponerTubo(50, 1);
        prioridadGrandes.reponerTubo(5, 10);
        prioridadGrandes.insertarMoneda(100);
        prioridadGrandes.seleccionarCanal(71);
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }
}
