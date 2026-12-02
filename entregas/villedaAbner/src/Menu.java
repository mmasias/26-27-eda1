import java.util.Scanner;

public class Menu {
    private Scanner scanner;

    public Menu() {
        scanner = new Scanner(System.in);
    }

    public int desplegarMenu(int saldoActual) {
        System.out.println("\n--- MAQUINA EXPENDEDORA ---");
        System.out.println("Saldo actual: " + saldoActual + " centimos");
        System.out.println("1. Insertar moneda");
        System.out.println("2. Seleccionar canal");
        System.out.println("3. Cancelar y devolver dinero");
        System.out.println("0. Apagar maquina");
        System.out.print("Elige una opcion: ");
        return scanner.nextInt();
    }

    public int recibirDinero() {
        System.out.print("Introduce moneda en centimos (200, 100, 50, 20, 10, 5): ");
        return scanner.nextInt();
    }

    public int pedirCanal() {
        System.out.print("Introduce el numero de canal: ");
        return scanner.nextInt();
    }
}