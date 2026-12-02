package entregas.uretaAaron;

import java.util.Scanner;

public class Menu {
    private final MaquinaExpendedora maquina;
    private final Scanner scanner;

    public Menu() {
        scanner = new Scanner(System.in);
        maquina = new MaquinaExpendedora(10);
        configurar();
    }

    private void configurar() {
        Canal agua = new Canal(33, "Agua", 100);
        Canal cola = new Canal(45, "Coca-Cola", 150);
        Canal patatas = new Canal(23, "Patatas", 125);
        Canal chocolate = new Canal(12, "Chocolate", 175);
        agua.reponer(5);
        cola.reponer(5);
        patatas.reponer(5);
        chocolate.reponer(5);
        maquina.agregarCanal(agua);
        maquina.agregarCanal(cola);
        maquina.agregarCanal(patatas);
        maquina.agregarCanal(chocolate);

        maquina.cargarTubo(200, 5);
        maquina.cargarTubo(100, 5);
        maquina.cargarTubo(50, 5);
        maquina.cargarTubo(20, 5);
        maquina.cargarTubo(10, 5);
        maquina.cargarTubo(5, 5);
    }

    public void iniciar() {
        boolean ejecutando = true;
        while (ejecutando) {
            System.out.println("\n--- MAQUINA EXPENDEDORA ---");
            System.out.println("1. Mostrar productos");
            System.out.println("2. Insertar moneda");
            System.out.println("3. Seleccionar codigo");
            System.out.println("4. Cancelar");
            System.out.println("5. Mostrar saldo");
            System.out.println("6. Mostrar tubos y hucha");
            System.out.println("7. Recaudar hucha");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            int opcion = -1;
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else if (scanner.hasNext()) {
                scanner.next();
            } else {
                opcion = 0;
            }

            switch (opcion) {
                case 1 -> maquina.mostrarProductos();
                case 2 -> {
                    System.out.print("Valor en centimos: ");
                    maquina.insertarMoneda(scanner.nextInt());
                }
                case 3 -> {
                    System.out.print("Codigo: ");
                    maquina.seleccionarCodigo(scanner.nextInt());
                }
                case 4 -> maquina.cancelarOperacion();
                case 5 -> System.out.println("Saldo: " + maquina.getSaldo() + " centimos");
                case 6 -> maquina.mostrarTubos();
                case 7 -> maquina.recaudar();
                case 0 -> {
                    if (maquina.getSaldo() > 0) {
                        maquina.cancelarOperacion();
                    }
                    System.out.println("Fin.");
                    ejecutando = false;
                }
                default -> System.out.println("Opcion invalida.");
            }
        }
    }
}