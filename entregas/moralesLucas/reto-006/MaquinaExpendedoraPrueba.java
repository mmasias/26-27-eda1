public class MaquinaExpendedoraPrueba {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   MAQUINA EXPENDEDORA");
        System.out.println("================================");

        System.out.println("\nCASO 1: SALDO INSUFICIENTE");

        MaquinaExpendedora m1 = new MaquinaExpendedora();

        Canal c1 = new Canal(33, 100, "Agua");
        c1.reponer(5);

        m1.agregarCanal(c1);
        m1.reponerMonedas(50, 5);
        m1.insertarMoneda(50);

        System.out.println(m1.comprar(33));
        System.out.println("Saldo: " + m1.getSaldo());

        System.out.println("\nCASO 2: CANAL AGOTADO");

        MaquinaExpendedora m2 = new MaquinaExpendedora();

        Canal c2 = new Canal(45, 100, "Refresco");

        m2.agregarCanal(c2);
        m2.insertarMoneda(100);

        System.out.println(m2.comprar(45));
        System.out.println(m2.cancelar());

        System.out.println("\nCASO 3: CODIGO INEXISTENTE");

        MaquinaExpendedora m3 = new MaquinaExpendedora();

        m3.insertarMoneda(50);

        System.out.println(m3.comprar(99));
        System.out.println("Saldo conservado: " + m3.getSaldo());
        System.out.println(m3.cancelar());

        System.out.println("\nCASO 4: SIN CAMBIO");

        MaquinaExpendedora m4 = new MaquinaExpendedora();

        Canal c4 = new Canal(23, 85, "Patatas");
        c4.reponer(5);

        m4.agregarCanal(c4);
        m4.insertarMoneda(100);

        System.out.println(m4.comprar(23));

        System.out.println("\nCASO 5: TUBO LLENO");

        MaquinaExpendedora m5 = new MaquinaExpendedora(1);

        m5.insertarMoneda(5);
        m5.insertarMoneda(5);

        System.out.println("Saldo actual: " + m5.getSaldo());
        System.out.println(m5.cancelar());

        System.out.println("\nCASO 6: CANCELAR");

        MaquinaExpendedora m6 = new MaquinaExpendedora();

        m6.insertarMoneda(50);
        m6.insertarMoneda(20);
        m6.insertarMoneda(10);

        System.out.println("Saldo antes de cancelar: "
                + m6.getSaldo());

        System.out.println(m6.cancelar());

        System.out.println("\nCASO 7: COMPRA CORRECTA");

        MaquinaExpendedora m7 = new MaquinaExpendedora();

        Canal c7 = new Canal(33, 75, "Agua");
        c7.reponer(5);

        m7.agregarCanal(c7);

        m7.reponerMonedas(5, 5);
        m7.reponerMonedas(10, 5);
        m7.reponerMonedas(20, 5);

        m7.insertarMoneda(100);

        System.out.println(m7.comprar(33));

        System.out.println("Unidades restantes: "
                + c7.getUnidades());

        m7.mostrarTubos();

        System.out.println("\nCANALES DE LA MAQUINA");

        m7.mostrarCanales();

        System.out.println("\n================================");
        System.out.println("       FIN DE LAS PRUEBAS");
        System.out.println("================================");
    }
}