package entregas;

public class PlanificadorCambio {
    private String metodoUsado;

    public int[] planificar(int importe, int[] valores, int[] disponibles) {
        int[] plan = mayorPrimero(importe, valores, disponibles);
        if (plan != null) {
            metodoUsado = "moneda mayor primero";
            return plan;
        }
        plan = exploracionCompleta(importe, valores, disponibles);
        metodoUsado = plan != null ? "exploración completa (la moneda mayor primero había fallado)" : "ninguno";
        return plan;
    }

    public String getMetodoUsado() {
        return metodoUsado;
    }

    private int[] mayorPrimero(int importe, int[] valores, int[] disponibles) {
        int[] plan = new int[valores.length];
        int restante = importe;
        for (int i = 0; i < valores.length; i++) {
            plan[i] = Math.min(disponibles[i], restante / valores[i]);
            restante -= plan[i] * valores[i];
        }
        return restante == 0 ? plan : null;
    }

    private int[] exploracionCompleta(int importe, int[] valores, int[] disponibles) {
        Pila<EstadoCambio> pendientes = new Pila<>();
        pendientes.apilar(new EstadoCambio(0, importe, new int[valores.length]));
        while (!pendientes.estaVacia()) {
            EstadoCambio estado = pendientes.desapilar();
            if (estado.getRestante() == 0) {
                return estado.getPlan();
            }
            if (estado.getIndice() < valores.length) {
                apilarAlternativas(pendientes, estado, valores, disponibles);
            }
        }
        return null;
    }

    private void apilarAlternativas(Pila<EstadoCambio> pendientes, EstadoCambio estado, int[] valores, int[] disponibles) {
        int i = estado.getIndice();
        int maximo = Math.min(disponibles[i], estado.getRestante() / valores[i]);
        for (int cantidad = 0; cantidad <= maximo; cantidad++) {
            int[] plan = estado.getPlan().clone();
            plan[i] = cantidad;
            pendientes.apilar(new EstadoCambio(i + 1, estado.getRestante() - cantidad * valores[i], plan));
        }
    }
}