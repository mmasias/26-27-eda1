

public class MaquinaExpendedoraPrueba {

    public static void main(String[] args) {

        Console console = new Console();

        MaquinaExpendedora maquina = new MaquinaExpendedora();

        console.writeln("\n");
        console.writeln("==========================================");
        console.writeln("       MAQUINA EXPENDEDORA - PRUEBA");
        console.writeln("==========================================");

        // 1. Creamos los canales
        console.writeln("\n--- 1. CREACION DE CANALES ---");

        Canal agua = new Canal(33, 100, "Agua");
        Canal chetos = new Canal(45, 150, "Chetos");

        maquina.añadirCanal(agua);
        maquina.añadirCanal(chetos);

        console.writeln("Canal 33: Agua - 100 centimos");
        console.writeln("Canal 45: Chetos - 150 centimos");

        // 2. Reponemos productos
        console.writeln("\n--- 2. REPOSICION DE PRODUCTOS ---");

        maquina.reponerCanal(33, 5);
        maquina.reponerCanal(45, 5);

        console.writeln("Agua: 5 unidades");
        console.writeln("Chetos: 5 unidades");

        // 3. Reponemos monedas
        console.writeln("\n--- 3. REPOSICION DE MONEDAS ---");

        maquina.reponerMonedas(50, 5);
        maquina.reponerMonedas(20, 5);
        maquina.reponerMonedas(10, 5);

        console.writeln("5 monedas de 50 centimos");
        console.writeln("5 monedas de 20 centimos");
        console.writeln("5 monedas de 10 centimos");

        // 4. Mostramos el estado inicial
        console.writeln("\n--- 4. ESTADO INICIAL ---");

        maquina.mostrarEstado();

        // 5. El cliente introduce monedas
        console.writeln("\n--- 5. INSERTAR MONEDAS ---");

        maquina.insertarMoneda(100);
        console.writeln("Cliente introduce 100 centimos");

        maquina.insertarMoneda(50);
        console.writeln("Cliente introduce 50 centimos");

        maquina.mostrarEstado();

        // 6. El cliente compra agua
        console.writeln("\n--- 6. REALIZAR COMPRA ---");

        console.writeln("Producto seleccionado: Agua");
        console.writeln("Precio: 100 centimos");
        console.writeln("Saldo: 150 centimos");

        boolean compraRealizada = maquina.comprar(33);

        // 7. Resultado
        console.writeln("\n--- 7. RESULTADO DE LA COMPRA ---");

        if (compraRealizada) {
            console.writeln("COMPRA REALIZADA CORRECTAMENTE");
        } else {
            console.writeln("COMPRA NO REALIZADA");
        }

        // 8. Estado final
        console.writeln("\n--- 8. ESTADO FINAL DE LA MAQUINA ---");

        maquina.mostrarEstado();

        console.writeln("\n==========================================");
        console.writeln("             FIN DE LA PRUEBA");
        console.writeln("==========================================");
    }
}
