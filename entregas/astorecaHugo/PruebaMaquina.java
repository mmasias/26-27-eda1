import java.util.Scanner;

public class PruebaMaquina {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        MaquinaExpendedora maquina = new MaquinaExpendedora();

        Canal canal1 = new Canal(1, "Agua", 100);
        Canal canal2 = new Canal(2, "Cocacola", 150);
        Canal canal3 = new Canal(3, "Patatas", 125);
        Canal canal4 = new Canal(4, "Chocolate", 80);
        Canal canal5 = new Canal(5, "Galletas", 200);

        canal1.reponer(3);
        canal2.reponer(3);
        canal3.reponer(3);
        canal4.reponer(3);
        canal5.reponer(3);

        maquina.agregarCanal(canal1);
        maquina.agregarCanal(canal2);
        maquina.agregarCanal(canal3);
        maquina.agregarCanal(canal4);
        maquina.agregarCanal(canal5);

        maquina.reponerMonedas(5, 10);
        maquina.reponerMonedas(10, 10);
        maquina.reponerMonedas(20, 10);
        maquina.reponerMonedas(50, 10);
        maquina.reponerMonedas(100, 10);
        maquina.reponerMonedas(200, 10);

        int opcion;

        do {

            System.out.println("\n================================");
            System.out.println("       MAQUINA EXPENDEDORA");
            System.out.println("================================");

            System.out.println("1. Ver productos");
            System.out.println("2. Introducir moneda");
            System.out.println("3. Comprar producto");
            System.out.println("4. Consultar saldo");
            System.out.println("5. Cancelar compra");
            System.out.println("0. Apagar maquina");

            System.out.println("================================");
            System.out.print("Selecciona una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:

                    System.out.println("\n========== PRODUCTOS ==========");

                    System.out.println("Codigo: 1");
                    System.out.println("Producto: Agua");
                    System.out.println("Precio: 100 centimos");
                    System.out.println("Estado: " + (canal1.estaAgotado() ? "AGOTADO" : "DISPONIBLE"));

                    System.out.println("-------------------------------");

                    System.out.println("Codigo: 2");
                    System.out.println("Producto: Cocacola");
                    System.out.println("Precio: 150 centimos");
                    System.out.println("Estado: " + (canal2.estaAgotado() ? "AGOTADO" : "DISPONIBLE"));

                    System.out.println("-------------------------------");

                    System.out.println("Codigo: 3");
                    System.out.println("Producto: Patatas");
                    System.out.println("Precio: 125 centimos");
                    System.out.println("Estado: " + (canal3.estaAgotado() ? "AGOTADO" : "DISPONIBLE"));

                    System.out.println("-------------------------------");

                    System.out.println("Codigo: 4");
                    System.out.println("Producto: Chocolate");
                    System.out.println("Precio: 80 centimos");
                    System.out.println("Estado: " + (canal4.estaAgotado() ? "AGOTADO" : "DISPONIBLE"));

                    System.out.println("-------------------------------");

                    System.out.println("Codigo: 5");
                    System.out.println("Producto: Galletas");
                    System.out.println("Precio: 200 centimos");
                    System.out.println("Estado: " + (canal5.estaAgotado() ? "AGOTADO" : "DISPONIBLE"));

                    System.out.println("===============================");

                    break;

                case 2:

                    System.out.println("\nMonedas disponibles:");
                    System.out.println("5, 10, 20, 50, 100 y 200 centimos");

                    System.out.print("Introduce una moneda: ");

                    int moneda = teclado.nextInt();

                    int saldoAnterior = maquina.getSaldo();

                    maquina.insertarMoneda(moneda);

                    if (maquina.getSaldo() > saldoAnterior) {
                        System.out.println("Moneda aceptada.");
                    }

                    System.out.println("Saldo actual: "
                            + maquina.getSaldo() + " centimos");

                    break;

                case 3:

                    System.out.println("\n------ COMPRAR PRODUCTO ------");

                    System.out.print("Introduce el codigo del producto: ");

                    int codigo = teclado.nextInt();

                    Canal canal = maquina.buscarCanal(codigo);

                    if (canal == null) {

                        System.out.println("El codigo no existe.");

                    } else if (canal.estaAgotado()) {

                        System.out.println("El producto esta agotado.");

                    } else if (maquina.getSaldo() < canal.getPrecio()) {

                        System.out.println("Saldo insuficiente.");
                        System.out.println("Precio: " + canal.getPrecio()
                                + " centimos");
                        System.out.println("Saldo actual: "
                                + maquina.getSaldo() + " centimos");

                    } else {

                        boolean compra = maquina.comprar(codigo);

                        if (compra) {

                            System.out.println("\n¡COMPRA REALIZADA!");
                            System.out.println("Producto: "
                                    + obtenerNombre(codigo));
                            System.out.println("Precio: "
                                    + canal.getPrecio() + " centimos");
                            System.out.println("Recoge tu producto.");
                            System.out.println("Gracias por tu compra.");

                        } else {

                            System.out.println("No se ha podido realizar la compra.");
                            System.out.println("Comprueba el cambio disponible.");
                        }
                    }

                    break;

                case 4:

                    System.out.println("\nSaldo disponible: "
                            + maquina.getSaldo() + " centimos");

                    break;

                case 5:

                    System.out.println("\nCancelando compra...");

                    maquina.cancelarCompra();

                    System.out.println("Compra cancelada.");
                    System.out.println("Saldo actual: "
                            + maquina.getSaldo() + " centimos");

                    break;

                case 0:

                    System.out.println("\nApagando maquina...");

                    if (maquina.getSaldo() > 0) {
                        maquina.cancelarCompra();
                    }

                    System.out.println("Maquina apagada.");

                    break;

                default:

                    System.out.println("Opcion no valida.");

                    break;
            }

        } while (opcion != 0);

        teclado.close();
    }

    private static void mostrarProducto(Canal canal, String nombre) {

        System.out.println("\nCodigo: " + canal.getCodigo());
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + canal.getPrecio() + " centimos");

        if (canal.estaAgotado()) {
            System.out.println("Estado: AGOTADO");
        } else {
            System.out.println("Estado: DISPONIBLE");
        }
    }

    private static String obtenerNombre(int codigo) {

        switch (codigo) {
            case 1:
                return "Agua";
            case 2:
                return "Cocacola";
            case 3:
                return "Patatas";
            case 4:
                return "Chocolate";
            case 5:
                return "Galletas";
            default:
                return "Producto desconocido";
        }
    }
}