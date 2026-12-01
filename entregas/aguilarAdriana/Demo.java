package entregas.aguilarAdriana;

public class Demo {

    static final int CAPACIDAD_TUBOS = 10;

    static MaquinaExpendedora crearMaquinaDemo() {
        MaquinaExpendedora maquina = new MaquinaExpendedora(CAPACIDAD_TUBOS);
        maquina.instalarCanal(1, 100);
        maquina.instalarCanal(2, 150);
        maquina.instalarCanal(3, 120);
        maquina.reponerCanal(1, 2);
        maquina.reponerCanal(2, 1);
        maquina.cargarTubo(5, 3);
        maquina.cargarTubo(10, 3);
        maquina.cargarTubo(20, 3);
        maquina.cargarTubo(50, 3);
        return maquina;
    }

    public static void main(String[] args) {
        MaquinaExpendedora maquina = crearMaquinaDemo();

        System.out.println("Compra del canal 2 (150 c) pagando con 200 c:");
        maquina.insertarMoneda(200);
        maquina.seleccionar(2);

        System.out.println("Compra del canal 1 (100 c) con dos monedas de 50 c:");
        maquina.insertarMoneda(50);
        maquina.insertarMoneda(50);
        maquina.seleccionar(1);
    }
}
