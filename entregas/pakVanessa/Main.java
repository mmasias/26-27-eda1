import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        MaquinaExpendedora maquina = new MaquinaExpendedora();

        Canal canal1 = new Canal("A1", "Agua", 100);
        Canal canal2 = new Canal("A2", "Coca Cola", 150);
        Canal canal3 = new Canal("B1", "Patatas", 125);
        Canal canal4 = new Canal("B2", "Chocolate", 175);

        canal1.reponer(5);
        canal2.reponer(5);
        canal3.reponer(5);
        canal4.reponer(5);

        maquina.agregarCanal(canal1);
        maquina.agregarCanal(canal2);
        maquina.agregarCanal(canal3);
        maquina.agregarCanal(canal4);

        maquina.cargarCambio(200, 5);
        maquina.cargarCambio(100, 5);
        maquina.cargarCambio(50, 5);
        maquina.cargarCambio(20, 5);
        maquina.cargarCambio(10, 5);
        maquina.cargarCambio(5, 5);

        int opcion;

        do {

            System.out.println("\n==========================");
            System.out.println("   MAQUINA EXPENDEDORA");
            System.out.println("==========================");

            System.out.println("1. Mostrar productos");
            System.out.println("2. Insertar moneda");
            System.out.println("3. Comprar producto");
            System.out.println("4. Cancelar compra");
            System.out.println("5. Mostrar saldo");
            System.out.println("6. Mostrar tubos");
            System.out.println("7. Recaudar excedente");
            System.out.println("8. Reponer productos");
            System.out.println("0. Salir");

            System.out.print("Selecciona una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    maquina.mostrarProductos();
                    break;

                case 2:
                    System.out.print("Valor en centimos: ");
                    int moneda = teclado.nextInt();
                    maquina.insertarMoneda(moneda);
                    break;

                case 3:
                    System.out.print("Codigo del producto: ");
                    String codigo = teclado.next();
                    maquina.comprar(codigo);
                    break;

                case 4:
                    maquina.cancelarCompra();
                    break;

                case 5:
                    System.out.println(
                        "Saldo actual: " +
                        maquina.getSaldo() + " centimos"
                    );
                    break;

                case 6:
                    maquina.mostrarTubos();
                    break;

                case 7:
                    maquina.recaudar();
                    break;

                case 8:
                    System.out.print("Codigo del canal: ");
                    String codigoCanal = teclado.next();

                    Canal canal = maquina.buscarCanal(codigoCanal);

                    if (canal != null) {

                        System.out.print("Cantidad a reponer: ");
                        int cantidad = teclado.nextInt();

                        if (cantidad > 0) {
                            canal.reponer(cantidad);
                            System.out.println("Canal repuesto.");
                        } else {
                            System.out.println("Cantidad incorrecta.");
                        }

                    } else {
                        System.out.println("Canal inexistente.");
                    }

                    break;

                case 0:
                    if (maquina.getSaldo() > 0) {
                        maquina.cancelarCompra();
                    }

                    System.out.println("Fin del programa.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);

        teclado.close();
    }
}