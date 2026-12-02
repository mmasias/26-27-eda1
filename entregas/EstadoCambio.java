package entregas;

public class EstadoCambio {
    private final int indice;
    private final int restante;
    private final int[] plan;

    public EstadoCambio(int indice, int restante, int[] plan) {
        this.indice = indice;
        this.restante = restante;
        this.plan = plan;
    }

    public int getIndice() {
        return indice;
    }

    public int getRestante() {
        return restante;
    }

    public int[] getPlan() {
        return plan;
    }
}