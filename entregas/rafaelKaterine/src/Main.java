public class Main {

    public static void main(String[] args) {

        MaquinaExpendedora maquina =
                new MaquinaExpendedora(10);

        maquina.guardarMonedaInicial(200);
        maquina.guardarMonedaInicial(100);
        maquina.guardarMonedaInicial(100);
        maquina.guardarMonedaInicial(50);
        maquina.guardarMonedaInicial(20);
        maquina.guardarMonedaInicial(10);
        maquina.guardarMonedaInicial(5);

        Canal canal1 = new Canal(33, "Patatas", 120);
        Canal canal2 = new Canal(45, "Agua", 150);
        Canal canal3 = new Canal(23, "Chocolate", 80);

        canal1.reponer(new Producto("Patatas"));
        canal1.reponer(new Producto("Patatas"));
        canal1.reponer(new Producto("Patatas"));

        canal2.reponer(new Producto("Agua"));
        canal2.reponer(new Producto("Agua"));

        canal3.reponer(new Producto("Chocolate"));
        canal3.reponer(new Producto("Chocolate"));

        maquina.agregarCanal(canal1);
        maquina.agregarCanal(canal2);
        maquina.agregarCanal(canal3);

        System.out.println("===== PRUEBA DE COMPRA =====");

        maquina.insertarMoneda(200);
        maquina.comprar(33);

        System.out.println("\n===== PRUEBA DE CANCELACIÓN =====");

        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);
        maquina.insertarMoneda(20);

        Pila<Moneda> devueltas = maquina.cancelar();

        System.out.println("Monedas devueltas:");

        while (!devueltas.estaVacia()) {
            Moneda moneda = devueltas.desapilar();

            System.out.println(
                    moneda.getValor() / 100.0 + " euros"
            );
        }
    }
}