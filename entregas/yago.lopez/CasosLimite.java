public class CasosLimite {

    public static void main(String[] args) {
        Carrera carrera = new Carrera("Carrera de prueba");
        carrera.añadirAsignatura("A", "Asignatura A", 1, 6, "BA");
        carrera.añadirAsignatura("B", "Asignatura B", 2, 6, "BA");
        carrera.añadirAsignatura("C", "Asignatura C", 3, 6, "OB");
        carrera.conectar("A", "B");
        carrera.conectar("B", "C");

        Expediente expediente = new Expediente(carrera);
        Pantalla pantalla = new Pantalla(carrera, expediente);
        Recorridos recorridos = new Recorridos(carrera);
        OrdenTopologico orden = new OrdenTopologico(carrera);
        Planificador planificador = new Planificador(carrera, expediente);

        Pantalla.titulo("Códigos que no existen");
        carrera.añadirAsignatura("A", "Otra A", 1, 6, "BA");
        carrera.conectar("A", "ZZZ");
        carrera.conectar("A", "A");
        carrera.conectar("A", "B");
        carrera.repetir("ZZZ");
        expediente.marcar("ZZZ", EstadoAsignatura.APROBADA);
        pantalla.imprimirConexiones("ZZZ");
        recorridos.imprimirRuta("ZZZ", "C");
        recorridos.imprimirTodoLoPrevio("ZZZ");
        planificador.imprimirImpactoDeSuspender("ZZZ");
        System.out.println("¿Hay camino ZZZ → C? " + recorridos.hayCamino("ZZZ", "C"));
        pantalla.imprimirConexiones("A");

        Pantalla.titulo("Repetir dos veces la misma asignatura");
        carrera.repetir("B");
        carrera.repetir("B");
        expediente.establecerSemestreActual(3);
        pantalla.imprimirRepeticiones();
        pantalla.imprimirConexiones("B");
        recorridos.imprimirRuta("A", "C");
        planificador.comprobarCalendario();

        Pantalla.titulo("Repetir la última: el plan se alarga");
        carrera.repetir("C");
        expediente.establecerSemestreActual(3);
        pantalla.imprimirPlan();

        Pantalla.titulo("Una conexión hacia atrás crea un ciclo");
        carrera.conectar("C", "A");
        orden.imprimirOrdenParaCursar();
        orden.imprimirCadenaMasLarga();
    }
}