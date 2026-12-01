import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        MaquinaExpendedora m=new MaquinaExpendedora(10);
        Canal a=new Canal(33,"Patatas",125), b=new Canal(45,"Agua",75), c=new Canal(23,"Chocolate",150);
        a.reponer("ayer"); a.reponer("hoy"); b.reponer("hoy"); c.reponer("hoy");
        m.agregarCanal(a,"Snacks"); m.agregarCanal(b,"Bebidas"); m.agregarCanal(c,"Dulces");
        for(int v:new int[]{5,10,20,50,100,200}) for(int i=0;i<3;i++) m.cargarMoneda(v);
        Scanner sc=new Scanner(System.in);
        boolean seguir=true;
        while(seguir) {
            System.out.println("\nSaldo: "+m.saldo()+" c | 1 Canales | 2 Moneda | 3 Comprar | 4 Cancelar | 5 Tarjeta | 6 Historial | 7 Categorías | 0 Salir");
            if(!sc.hasNextLine()) { m.cancelar(); break; }
            try {
                int opcion=Integer.parseInt(sc.nextLine().trim());
                switch(opcion) {
                    case 1: m.mostrarCanales(); break;
                    case 2: System.out.println("Moneda en céntimos:"); m.insertarMoneda(Integer.parseInt(sc.nextLine().trim())); break;
                    case 3: System.out.println("Código:"); m.comprar(Integer.parseInt(sc.nextLine().trim())); break;
                    case 4: m.cancelar(); break;
                    case 5:
                        System.out.println("Código:"); int codigo=Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Simulación: 1 aprobado, 2 rechazado, 3 tiempo agotado");
                        int estado=Integer.parseInt(sc.nextLine().trim());
                        if(estado>=1 && estado<=3) m.comprarConTarjeta(codigo,EstadoTarjeta.values()[estado-1]); else System.out.println("Estado inválido"); break;
                    case 6: m.mostrarHistorial(); break;
                    case 7: m.mostrarMenu(); break;
                    case 0: m.cancelar(); seguir=false; break;
                    default: System.out.println("Opción inválida");
                }
            } catch(NumberFormatException e) { System.out.println("Introduce un número entero."); }
            catch(java.util.NoSuchElementException e) { m.cancelar(); break; }
        }
        sc.close();
    }
}