import java.util.Scanner;

public class Console {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        MaquinaExpendedora maquina = new MaquinaExpendedora(20);

        maquina.agregarCanal(33, "Agua", 150, 5);
        maquina.agregarCanal(45, "Refresco", 200, 5);
        maquina.agregarCanal(23, "Galletas", 100, 5);

        maquina.reponerMonedas(5, 10);
        maquina.reponerMonedas(10, 10);
        maquina.reponerMonedas(20, 10);
        maquina.reponerMonedas(50, 10);
        maquina.reponerMonedas(100, 10);
        maquina.reponerMonedas(200, 10);

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n===== MAQUINA EXPENDEDORA =====");
            System.out.println("1. Mostrar productos");
            System.out.println("2. Introducir moneda");
            System.out.println("3. Comprar producto");
            System.out.println("4. Cancelar compra");
            System.out.println("5. Mostrar saldo");
            System.out.println("6. Mostrar monedas");
            System.out.println("0. Salir");

            System.out.print("Selecciona una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    maquina.mostrarCanales();
                    break;

                case 2:
                    System.out.println("Monedas aceptadas:");
                    System.out.println("5, 10, 20 y 50 centimos");
                    System.out.println("1 y 2 euros");
                    System.out.print("Introduce moneda: ");
                    maquina.insertarMoneda(teclado.nextInt());
                    break;

                case 3:
                    System.out.print("Codigo del canal: ");
                    maquina.comprar(teclado.nextInt());
                    break;

                case 4:
                    maquina.cancelar();
                    break;

                case 5:
                    maquina.mostrarSaldo();
                    break;

                case 6:
                    maquina.mostrarTubos();
                    break;

                case 0:
                    maquina.cancelar();
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }
        }

        teclado.close();
    }
}