public class Simulacion {

    public static void main(String[] args) {
        Grado grado = DatosUneatlantico.crearGrado();

        titulo("1. El plan: matriz de 4 cursos x 2 semestres");
        grado.imprimirPlan();

        titulo("2. El catálogo: ABB por código");
        catalogo(grado);

        titulo("3. Las dependencias: grafo dirigido");
        dependencias(grado);

        titulo("4. Matrícula: casos límite");
        matricula(grado);

        titulo("5. Lista de espera de una optativa con cupo (Cola)");
        listaDeEspera(grado);

        titulo("6. Un plan mal cargado: ciclo en las dependencias");
        ciclo();
    }

    private static void catalogo(Grado grado) {
        System.out.println("  Asignaturas en el catálogo: " + grado.numeroDeAsignaturas());
        System.out.println("  Altura cargando por medianas: " + grado.alturaDelCatalogo() + " niveles");

        Catalogo enOrden = new Catalogo();
        Recorrido<Asignatura> recorrido = grado.asignaturasEnOrden().recorrido();
        while (recorrido.haySiguiente()) {
            enOrden.insertar(recorrido.siguiente());
        }
        System.out.println("  Altura si se cargara en el orden del plan: " + enOrden.altura() + " niveles (degenera en lista)");

        System.out.println("  buscar(2140) -> " + grado.buscar(2140));
        System.out.println("  buscar(9999) -> " + grado.buscar(9999));
    }

    private static void dependencias(Grado grado) {
        int nodos = grado.numeroDeAsignaturas();
        int aristas = grado.numeroDeDependencias();
        System.out.println("  " + nodos + " asignaturas, " + aristas + " dependencias");
        System.out.printf("  Una matriz de adyacencia tendría %d celdas para %d aristas (%.1f %% ocupado)%n",
                nodos * nodos, aristas, 100.0 * aristas / (nodos * nodos));
        System.out.println("  ¿Plan sin ciclos? " + grado.planSinCiclos());

        Asignatura tfg = grado.buscar(4210);
        System.out.println();
        System.out.println("  Antes del " + tfg.getNombre() + " hay que superar (DFS hacia atrás, con Pila):");
        imprimir(grado.alcanzables(tfg, false));

        Asignatura prg1 = grado.buscar(1120);
        System.out.println();
        System.out.println("  Si no se supera " + prg1.getNombre() + ", queda bloqueado (DFS hacia delante, con Pila):");
        imprimir(grado.alcanzables(prg1, true));

        System.out.println();
        System.out.println("  Orden mínimo de cursado (Kahn, con Cola):");
        grado.imprimirOleadas();
    }

    private static void matricula(Grado grado) {
        Alumno ana = new Alumno("Ana");
        int[] primero = { 1110, 1120, 1130, 1140, 1150, 1210, 1220, 1230, 1240, 1250 };
        double[] notas = { 7.5, 8, 6, 5.5, 7, 6.5, 9, 8, 5, 7 };
        for (int i = 0; i < primero.length; i++) {
            ana.registrarSuperada(grado.buscar(primero[i]), notas[i]);
        }
        System.out.printf("  Ana ha superado 1º entero: %d ECTS, media %.2f%n", ana.creditosSuperados(), ana.notaMedia());

        Alumno luis = new Alumno("Luis");
        int[] luisSuperadas = { 1110, 1130, 1140, 1150, 1210, 1230, 1240, 1250 };
        for (int i = 0; i < luisSuperadas.length; i++) {
            luis.registrarSuperada(grado.buscar(luisSuperadas[i]), 6);
        }
        System.out.println("  Luis ha superado 1º salvo Programación I y II: " + luis.creditosSuperados() + " ECTS");
        System.out.println();

        caso("Ana se matricula de 2º S1", "");
        int[] segundoS1 = { 2110, 2120, 2130, 2140, 2150 };
        for (int i = 0; i < segundoS1.length; i++) {
            System.out.println("    " + grado.matricular(ana, segundoS1[i]));
        }
        caso("Requisito matriculado pero no superado", grado.matricular(ana, 2240));
        caso("Código inexistente", grado.matricular(ana, 9999));
        caso("Asignatura ya superada", grado.matricular(ana, 1120));
        caso("Asignatura ya matriculada", grado.matricular(ana, 2130));
        caso("Requisito suspendido", grado.matricular(luis, 1220));
        caso("Requisito de un requisito", grado.matricular(luis, 2140));

        caso("Ana completa hasta el máximo de créditos", "");
        int[] mas = { 2210, 2220, 2250, 3130, 3220 };
        for (int i = 0; i < mas.length; i++) {
            System.out.println("    " + grado.matricular(ana, mas[i]));
        }
        caso("Superar el máximo de créditos", grado.matricular(ana, 3151));
        caso("Anular algo que no está matriculado", grado.anularMatricula(luis, 2140));
        System.out.println();
        ana.imprimirMatricula();
    }

    private static void listaDeEspera(Grado grado) {
        Asignatura laboratorio = grado.buscar(3155);
        System.out.println("  " + laboratorio + ": " + laboratorio.getCupo().getPlazas() + " plazas");
        Alumno bea = new Alumno("Bea");
        Alumno carlos = new Alumno("Carlos");
        Alumno dani = new Alumno("Dani");
        Alumno eva = new Alumno("Eva");
        Alumno fran = new Alumno("Fran");

        caso("Llegan cuatro alumnos", "");
        System.out.println("    " + grado.matricular(bea, 3155));
        System.out.println("    " + grado.matricular(carlos, 3155));
        System.out.println("    " + grado.matricular(dani, 3155));
        System.out.println("    " + grado.matricular(eva, 3155));
        caso("Pedir plaza estando ya en la cola", grado.matricular(dani, 3155));
        caso("Dos optativas del mismo bloque", grado.matricular(bea, 3151));
        caso("Salir de la cola por el medio", grado.renunciarAEspera(dani, 3155));
        caso("Volver a la cola tras renunciar", grado.matricular(dani, 3155));
        caso("Se libera una plaza: la cola descarta a quien renunció", grado.anularMatricula(bea, 3155));

        caso("Fran se pone a la cola y, mientras espera, coge otra del bloque", "");
        System.out.println("    " + grado.matricular(fran, 3155));
        System.out.println("    " + grado.matricular(fran, 3151));
        caso("Se libera otra plaza: quien ya no cumple se descarta", grado.anularMatricula(carlos, 3155));
        System.out.println("  Estado final: " + laboratorio.getCupo().getOcupadas() + "/" + laboratorio.getCupo().getPlazas()
                + " plazas ocupadas, " + laboratorio.getCupo().getEnEspera() + " en la cola");
    }

    private static void ciclo() {
        Grado roto = DatosUneatlantico.crearGrado();
        System.out.println("  Se añade por error: EDA II -> Programación II");
        roto.agregarDependencia(2240, 1220);
        System.out.println("  ¿Plan sin ciclos? " + roto.planSinCiclos());
        System.out.println("  No se pueden ordenar (forman el ciclo o dependen de él):");
        imprimir(roto.sinOrdenar());
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("== " + texto + " ==");
    }

    private static void caso(String nombre, String resultado) {
        System.out.println("  > " + nombre);
        if (!resultado.isEmpty()) {
            System.out.println("    " + resultado);
        }
    }

    private static void imprimir(Lista<Asignatura> asignaturas) {
        Recorrido<Asignatura> recorrido = asignaturas.recorrido();
        while (recorrido.haySiguiente()) {
            System.out.println("    - " + recorrido.siguiente());
        }
    }
}
