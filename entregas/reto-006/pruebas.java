public class pruebas {

    public static void main(String[] args) {

        System.out.println("===== PRUEBA 1: COMPRA CORRECTA =====");

        maquinaExpendedora maquina1 = new maquinaExpendedora();

        maquina1.agregarCanal(1, "Agua", 50);
        maquina1.reponerCanal(1, 2);

        maquina1.insertarMoneda(50);
        maquina1.comprar(1);


        System.out.println();
        System.out.println("===== PRUEBA 2: DEVOLUCION DE CAMBIO =====");

        maquina1.insertarMoneda(100);
        maquina1.comprar(1);


        System.out.println();
        System.out.println("===== PRUEBA 3: SALDO INSUFICIENTE =====");

        maquinaExpendedora maquina2 = new maquinaExpendedora();

        maquina2.agregarCanal(2, "Refresco", 100);
        maquina2.reponerCanal(2, 2);

        maquina2.insertarMoneda(50);
        maquina2.comprar(2);
        maquina2.cancelar();


        System.out.println();
        System.out.println("===== PRUEBA 4: CANAL INEXISTENTE =====");

        maquina2.comprar(99);


        System.out.println();
        System.out.println("===== PRUEBA 5: CANAL AGOTADO =====");

        maquinaExpendedora maquina3 = new maquinaExpendedora();

        maquina3.agregarCanal(3, "Patatas", 50);
        maquina3.insertarMoneda(50);
        maquina3.comprar(3);
        maquina3.cancelar();


        System.out.println();
        System.out.println("===== PRUEBA 6: CANCELACION =====");

        maquinaExpendedora maquina4 = new maquinaExpendedora();

        maquina4.insertarMoneda(20);
        maquina4.insertarMoneda(10);
        maquina4.cancelar();


        System.out.println();
        System.out.println("===== PRUEBA 7: TUBO LLENO =====");

        maquinaExpendedora maquina5 = new maquinaExpendedora();

        maquina5.agregarCanal(5, "Chicle", 5);
        maquina5.reponerCanal(5, 11);

        for (int i = 0; i < 10; i++) {
            maquina5.insertarMoneda(5);
            maquina5.comprar(5);
        }

        maquina5.insertarMoneda(5);


        System.out.println();
        System.out.println("===== PRUEBA 8: SIN CAMBIO DISPONIBLE =====");

        maquinaExpendedora maquina6 = new maquinaExpendedora();

        maquina6.agregarCanal(6, "Agua", 50);
        maquina6.reponerCanal(6, 2);

        maquina6.insertarMoneda(100);
        maquina6.comprar(6);

        maquina6.cancelar();


        System.out.println();
        System.out.println("===== PRUEBA 9: CAMBIO CON VARIAS DENOMINACIONES =====");

        maquinaExpendedora maquina7 = new maquinaExpendedora();

        maquina7.agregarCanal(7, "Agua", 20);
        maquina7.reponerCanal(7, 2);

        maquina7.agregarCanal(8, "Chicle", 10);
        maquina7.reponerCanal(8, 2);

        maquina7.insertarMoneda(20);
        maquina7.comprar(7);

        maquina7.insertarMoneda(10);
        maquina7.comprar(8);

        maquina7.insertarMoneda(50);
        maquina7.comprar(7);


        System.out.println();
        System.out.println("===== PRUEBA 10: MONEDA CON TUBO LLENO =====");

        maquinaExpendedora maquina8 = new maquinaExpendedora();

        maquina8.agregarCanal(9, "Chicle", 5);
        maquina8.reponerCanal(9, 10);

        for (int i = 0; i < 10; i++) {
            maquina8.insertarMoneda(5);
            maquina8.comprar(9);
        }

        maquina8.insertarMoneda(5);
        maquina8.cancelar();

    }
}