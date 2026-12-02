package entregas.uretaAaron;

public class PruebasCasosLimite {
    public static void main(String[] args) {
        System.out.println("PRUEBAS DE CASOS LIMITE\n");

        MaquinaExpendedora maquina = new MaquinaExpendedora(3);

        Canal agua = new Canal(33, "Agua 50cl", 100);
        agua.reponer(2);

        Canal cafe = new Canal(45, "Cafe solo", 120);

        Canal refresco = new Canal(23, "Refresco", 140);
        refresco.reponer(2);

        maquina.agregarCanal(agua);
        maquina.agregarCanal(cafe);
        maquina.agregarCanal(refresco);

        maquina.cargarTubo(100, 3);
        maquina.cargarTubo(50, 1);

        System.out.println("1. Saldo insuficiente:");
        maquina.insertarMoneda(50);
        maquina.seleccionarCodigo(33);
        System.out.println();

        System.out.println("2. Codigo inexistente:");
        maquina.seleccionarCodigo(99);
        System.out.println();

        System.out.println("3. Canal agotado:");
        maquina.insertarMoneda(100);
        maquina.seleccionarCodigo(45);
        System.out.println();

        System.out.println("4. Cancelar a mitad de operacion:");
        maquina.cancelarOperacion();
        System.out.println();

        System.out.println("5. Sin monedas para el cambio:");
        maquina.insertarMoneda(200);
        maquina.seleccionarCodigo(23);
        System.out.println();

        System.out.println("6. Tubo de monedas lleno:");
        maquina.insertarMoneda(100);
        maquina.seleccionarCodigo(33);
        System.out.println("Total en la hucha: " + maquina.getTotalHucha() + " centimos.");
    }
}

/*
 * REFLEXION 2THINK 
 *
 * 1. Existe alguna situacion en la que este metodo falle teniendo monedas suficientes?
 * Si. Si la maquina tiene que devolver 60 centimos de cambio y en los tubos solo quedan
 * monedas de 50 centimos y de 20 centimos (sin ninguna de 10 ni de 5 centimos), el metodo falla.
 * Al buscar siempre la moneda mas grande que quepa, primero coge la de 50 centimos y luego
 * le faltan 10 centimos que no puede completar, por lo que rechaza la venta. Sin embargo,
 * si tenia monedas suficientes para dar los 60 centimos entregando tres monedas de 20 centimos
 * (20 + 20 + 20 = 60).
 *
 * 2. Importa para una maquina de estas?
 * En el dia a dia importa muy poco. En una maquina real las monedas pequenas (5 y 10 centimos)
 * son las que mas circulan, asi que es muy raro quedarse sin ellas mientras aun quedan de 20 y 50.
 * Compensa mucho mas usar este metodo directo, rapido y facil de entender antes que complicar
 * el programa probando todas las combinaciones posibles de monedas para evitar un caso tan puntual.
 */