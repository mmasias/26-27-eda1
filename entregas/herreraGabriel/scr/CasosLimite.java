public class CasosLimite {

    public static Maquina maquinaDeEjemplo() {
        Maquina maquina = new Maquina(5);
        maquina.instalarCanal(33, "Agua", 100, 6);
        maquina.instalarCanal(45, "Chocolatina", 140, 6);
        maquina.instalarCanal(23, "Patatas", 120, 6);
        maquina.instalarCanal(12, "Galletas", 90, 6);
        maquina.reponer(33, 4, 30);
        maquina.reponer(45, 4, 20);
        maquina.reponer(23, 1, 25);
        maquina.cargarCambio(100, 2);
        maquina.cargarCambio(50, 2);
        maquina.cargarCambio(20, 3);
        maquina.cargarCambio(10, 3);
        maquina.cargarCambio(5, 2);
        return maquina;
    }

    public static void titulo(String texto) {
        System.out.println();
        System.out.println("#".repeat(60));
        System.out.println("# " + texto);
        System.out.println("#".repeat(60));
    }

    public static void main(String[] args) {

        titulo("0. Compra normal con cambio");
        Maquina m = maquinaDeEjemplo();
        m.insertar(200);
        m.seleccionar(45);
        m.mostrar();

        titulo("1. Saldo insuficiente");
        m = maquinaDeEjemplo();
        m.insertar(50);
        m.insertar(20);
        m.seleccionar(33);
        m.insertar(20);
        m.insertar(10);
        m.seleccionar(33);

        titulo("2. Canal agotado");
        m = maquinaDeEjemplo();
        m.insertar(100);
        m.insertar(20);
        m.seleccionar(23);
        m.insertar(100);
        m.insertar(20);
        m.seleccionar(23);
        m.seleccionar(12);
        m.cancelar();

        titulo("3. Codigo inexistente");
        m = maquinaDeEjemplo();
        m.insertar(100);
        m.seleccionar(99);
        m.seleccionar(33);

        titulo("4. Sin monedas para el cambio");
        m = new Maquina(5);
        m.instalarCanal(33, "Agua", 100, 6);
        m.reponer(33, 3, 30);
        m.cargarCambio(50, 1);
        m.insertar(200);
        m.seleccionar(33);
        m.mostrar();

        titulo("5. Tubo de monedas lleno");
        m = new Maquina(3);
        m.instalarCanal(33, "Agua", 100, 6);
        m.reponer(33, 3, 30);
        m.cargarCambio(50, 3);
        m.insertar(50);
        m.insertar(50);
        m.seleccionar(33);
        m.mostrar();

        titulo("6. Cancelar a mitad de operacion");
        m = maquinaDeEjemplo();
        m.insertar(50);
        m.insertar(20);
        m.insertar(10);
        m.cancelar();
        m.cancelar();

        titulo("Extra. Moneda no aceptada");
        m = maquinaDeEjemplo();
        m.insertar(2);

        titulo("Extra. Lo repuesto hoy no sale antes que lo de ayer");
        m = new Maquina(5);
        m.instalarCanal(33, "Agua", 100, 6);
        m.reponer(33, 2, 10);
        m.pasarDia();
        m.reponer(33, 2, 11);
        m.insertar(100);
        m.seleccionar(33);
        m.insertar(100);
        m.seleccionar(33);
        m.insertar(100);
        m.seleccionar(33);

        titulo("2Think. La moneda mayor primero falla teniendo monedas");
        m = new Maquina(5);
        m.instalarCanal(45, "Chocolatina", 140, 6);
        m.reponer(45, 3, 20);
        m.cargarCambio(50, 1);
        m.cargarCambio(20, 3);
        m.insertar(200);
        m.seleccionar(45);
        m.mostrar();

        titulo("Fase 5. Retirar caducados, informe de ventas y vaciar cajon");
        m = new Maquina(1);
        m.instalarCanal(33, "Agua", 100, 6);
        m.instalarCanal(45, "Chocolatina", 140, 6);
        m.reponer(33, 3, 1);
        m.reponer(45, 3, 5);
        m.cargarCambio(50, 1);
        m.cargarCambio(10, 1);
        m.insertar(100);
        m.seleccionar(33);
        m.insertar(100);
        m.insertar(50);
        m.seleccionar(45);
        m.pasarDia();
        m.reponer(33, 2, 9);
        m.retirarCaducados();
        m.insertar(100);
        m.seleccionar(33);
        m.informeVentas();
        m.mostrar();
        m.vaciarCajon();
    }
}