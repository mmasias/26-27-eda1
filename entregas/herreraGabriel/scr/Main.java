import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Maquina maquina = CasosLimite.maquinaDeEjemplo();
        Scanner scanner = new Scanner(System.in);
        boolean encendida = true;
        while (encendida) {
            maquina.mostrar();
            System.out.println("1 Insertar moneda (cent) | 2 Seleccionar codigo | 3 Cancelar | 0 Salir");
            int opcion = scanner.nextInt();
            if (opcion == 1) {
                System.out.print("Valor en centimos (5,10,20,50,100,200): ");
                maquina.insertar(scanner.nextInt());
            } else if (opcion == 2) {
                System.out.print("Codigo: ");
                maquina.seleccionar(scanner.nextInt());
            } else if (opcion == 3) {
                maquina.cancelar();
            } else if (opcion == 0) {
                encendida = false;
            }
        }
        scanner.close();
    }
}
