public class Pruebas {
    private static int correctas;
    private static void comprobar(boolean condicion) { if(!condicion) throw new AssertionError("Prueba fallida"); correctas++; System.out.println("OK"); }
    private static MaquinaExpendedora maquina(int precio,int capacidad,boolean stock) {
        MaquinaExpendedora m=new MaquinaExpendedora(capacidad); Canal c=new Canal(33,"Patatas",precio);
        if(stock) { c.reponer("ayer"); c.reponer("hoy"); } m.agregarCanal(c,"Snacks"); return m;
    }
    public static void main(String[] args) {
        MaquinaExpendedora m;
        System.out.println("1. Saldo insuficiente"); m=maquina(125,3,true); m.insertarMoneda(100); comprobar(!m.comprar(33)&&m.saldo()==100&&m.buscar(33).stock()==2);
        System.out.println("2. Canal agotado"); m=maquina(125,3,false); m.insertarMoneda(200); comprobar(!m.comprar(33)&&m.saldo()==0&&m.monedasEnTubo(200)==0);
        System.out.println("3. Código inexistente"); m=maquina(125,3,true); m.insertarMoneda(200); comprobar(!m.comprar(99)&&m.saldo()==200);
        System.out.println("4. Sin cambio"); m=maquina(125,3,true); m.insertarMoneda(200); comprobar(!m.comprar(33)&&m.saldo()==0&&m.buscar(33).stock()==2&&m.monedasEnTubo(200)==0);
        System.out.println("5. Tubo lleno"); m=maquina(100,1,true); m.cargarMoneda(100); m.insertarMoneda(100); comprobar(m.comprar(33)&&m.monedasRecaudadas()==1&&m.monedasEnTubo(100)==1);
        System.out.println("6. Cancelación"); m=maquina(125,3,true); m.insertarMoneda(50); m.insertarMoneda(20); m.cancelar(); comprobar(m.saldo()==0&&m.monedasEnTubo(50)==0&&m.monedasEnTubo(20)==0);
        System.out.println("7. Cambio exacto donde falla voraz"); m=maquina(140,4,true); m.cargarMoneda(50); for(int i=0;i<3;i++) m.cargarMoneda(20); m.insertarMoneda(200); comprobar(m.comprar(33)&&m.monedasEnTubo(50)==1&&m.monedasEnTubo(20)==0);
        System.out.println("8. FIFO"); Canal c=new Canal(33,"Patatas",100); c.reponer("ayer"); c.reponer("hoy"); comprobar(c.dispensar().getLote().equals("ayer")&&c.dispensar().getLote().equals("hoy"));
        System.out.println("9. Tarjeta rechazada y tiempo agotado"); m=maquina(100,3,true); comprobar(!m.comprarConTarjeta(33,EstadoTarjeta.RECHAZADO)&&!m.comprarConTarjeta(33,EstadoTarjeta.TIEMPO_AGOTADO)&&m.buscar(33).stock()==2);
        System.out.println("10. Tarjeta aprobada, historial y menú"); comprobar(m.comprarConTarjeta(33,EstadoTarjeta.APROBADO)&&m.ventas()==1&&m.monedasEnTubo(100)==0&&m.buscar(33).stock()==1); m.mostrarHistorial(); m.mostrarMenu();
        System.out.println("11. Moneda inválida"); comprobar(!m.insertarMoneda(1)&&m.saldo()==0);
        System.out.println("12. Excedente no disponible para cambio"); m=maquina(50,1,true); m.cargarMoneda(100); m.insertarMoneda(100); m.insertarMoneda(100); comprobar(!m.comprar(33)&&m.monedasEnTubo(100)==1&&m.monedasRecaudadas()==0);
        System.out.println("Pruebas superadas: "+correctas+"/12");
    }
}