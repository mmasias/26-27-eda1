
public class MaquinaExpendedoraPrueba {

    public static void main(String[] args) {

        Console console = new Console();

        console.writeln("\n==========================================");
        console.writeln("       PRUEBAS MAQUINA EXPENDEDORA");
        console.writeln("==========================================");

        console.writeln("\n========== PRUEBA 1: SALDO INSUFICIENTE ==========");

        MaquinaExpendedora maquina1 = new MaquinaExpendedora();

        Canal agua1 = new Canal(33, 100, "Agua");
        maquina1.añadirCanal(agua1);
        maquina1.reponerCanal(33, 5);

        maquina1.insertarMoneda(50);

        console.writeln("Precio: 100 centimos");
        console.writeln("Saldo: 50 centimos");

        maquina1.comprar(33);
        maquina1.mostrarEstado();

        console.writeln("\n========== PRUEBA 2: CANAL AGOTADO ==========");

        MaquinaExpendedora maquina2 = new MaquinaExpendedora();

        Canal agua2 = new Canal(33, 100, "Agua");
        maquina2.añadirCanal(agua2);

        maquina2.insertarMoneda(100);
        maquina2.comprar(33);
        maquina2.mostrarEstado();

        console.writeln("\n========== PRUEBA 3: CODIGO INEXISTENTE ==========");

        MaquinaExpendedora maquina3 = new MaquinaExpendedora();

        Canal agua3 = new Canal(33, 100, "Agua");
        maquina3.añadirCanal(agua3);
        maquina3.reponerCanal(33, 5);

        maquina3.insertarMoneda(100);
        maquina3.comprar(99);
        maquina3.mostrarEstado();

        console.writeln("\n========== PRUEBA 4: SIN CAMBIO ==========");

        MaquinaExpendedora maquina4 = new MaquinaExpendedora();

        Canal agua4 = new Canal(33, 100, "Agua");
        maquina4.añadirCanal(agua4);
        maquina4.reponerCanal(33, 5);

        maquina4.insertarMoneda(100);
        maquina4.insertarMoneda(50);

        console.writeln("Precio: 100 centimos");
        console.writeln("Saldo: 150 centimos");
        console.writeln("Reservas de monedas vacias");

        maquina4.comprar(33);
        maquina4.mostrarEstado();

        console.writeln("\n========== PRUEBA 5: TUBO LLENO ==========");

        MaquinaExpendedora maquina5 = new MaquinaExpendedora();

        int rechazadas = maquina5.reponerMonedas(50, 12);

        console.writeln("Se intentan introducir 12 monedas de 50 centimos");
        console.writeln("Capacidad maxima: 10");
        console.writeln("Monedas rechazadas: " + rechazadas);

        maquina5.mostrarEstado();

        console.writeln("\n========== PRUEBA 6: CANCELAR COMPRA ==========");

        MaquinaExpendedora maquina6 = new MaquinaExpendedora();

        maquina6.insertarMoneda(100);
        maquina6.insertarMoneda(50);

        console.writeln("El cliente introduce 150 centimos");

        maquina6.mostrarEstado();

        console.writeln("\nEl cliente cancela la compra");

        maquina6.cancelarCompra();
        maquina6.mostrarEstado();

        console.writeln("\n==========================================");
        console.writeln("          FIN DE TODAS LAS PRUEBAS");
        console.writeln("==========================================");
    }
}
