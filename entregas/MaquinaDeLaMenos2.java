package entregas;

public class MaquinaDeLaMenos2 {
    private MaquinaDeLaMenos2() {
    }

    public static Maquina crear() {
        Maquina maquina = new Maquina();
        maquina.instalarTubo(200, 10);
        maquina.instalarTubo(100, 15);
        maquina.instalarTubo(50, 20);
        maquina.instalarTubo(20, 30);
        maquina.instalarTubo(10, 30);
        maquina.instalarTubo(5, 30);
        maquina.instalarCanal(23, "Agua 50cl", 90, 8);
        maquina.instalarCanal(33, "Patatas", 120, 8);
        maquina.instalarCanal(45, "Chocolatina", 140, 8);
        maquina.instalarCanal(51, "Café frío", 175, 8);
        return maquina;
    }
}