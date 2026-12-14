public class Ejemplo {

    static class Nodo {
        String dato;
        Nodo siguiente;

        Nodo(String dato) {
            this.dato = dato;
        }
    }

    static class Lista {
        private Nodo primero;

        public void insertar(String dato) {
            Nodo nuevo = new Nodo(dato);

            if (primero == null) {
                primero = nuevo;
            } else {
                Nodo actual = primero;
                while (actual.siguiente != null) {
                    actual = actual.siguiente;
                }
                actual.siguiente = nuevo;
            }
        }

        public void insertarOrdenado(String dato) {
            Nodo nuevo = new Nodo(dato);

            if (primero == null || dato.compareTo(primero.dato) < 0) {
                nuevo.siguiente = primero;
                primero = nuevo;
            } else {
                Nodo actual = primero;
                while (actual.siguiente != null &&
                       actual.siguiente.dato.compareTo(dato) < 0) {
                    actual = actual.siguiente;
                }
                nuevo.siguiente = actual.siguiente;
                actual.siguiente = nuevo;
            }
        }

        public boolean contiene(String dato) {
            Nodo actual = primero;
            while (actual != null) {
                if (actual.dato.equals(dato)) return true;
                actual = actual.siguiente;
            }
            return false;
        }

        public void eliminar(String dato) {
            if (primero == null) return;

            if (primero.dato.equals(dato)) {
                primero = primero.siguiente;
                return;
            }

            Nodo actual = primero;
            while (actual.siguiente != null) {
                if (actual.siguiente.dato.equals(dato)) {
                    actual.siguiente = actual.siguiente.siguiente;
                    return;
                }
                actual = actual.siguiente;
            }
        }

        public int cantidad() {
            int contador = 0;
            Nodo actual = primero;
            while (actual != null) {
                contador++;
                actual = actual.siguiente;
            }
            return contador;
        }

        public String[] convertirArray() {
            String[] resultado = new String[cantidad()];
            Nodo actual = primero;
            int i = 0;

            while (actual != null) {
                resultado[i++] = actual.dato;
                actual = actual.siguiente;
            }
            return resultado;
        }

        public void mostrar() {
            Nodo actual = primero;
            while (actual != null) {
                System.out.println(actual.dato);
                actual = actual.siguiente;
            }
        }
    }

    static class Pila {
        private Nodo cima;

        public void apilar(String dato) {
            Nodo nuevo = new Nodo(dato);
            nuevo.siguiente = cima;
            cima = nuevo;
        }

        public String desapilar() {
            if (cima == null) return null;
            String dato = cima.dato;
            cima = cima.siguiente;
            return dato;
        }

        public boolean estaVacia() {
            return cima == null;
        }
    }

    static class Pizarra {
        private String[] opciones;
        private int[] votos;
        private int candidatos;

        public Pizarra(String[] nombres) {
            candidatos = nombres.length;
            opciones = new String[candidatos + 2];
            votos = new int[candidatos + 2];

            for (int i = 0; i < candidatos; i++) {
                opciones[i] = nombres[i];
            }

            opciones[candidatos] = "BLANCO";
            opciones[candidatos + 1] = "NULO";
        }

        private int buscar(String nombre) {
            for (int i = 0; i < opciones.length; i++) {
                if (opciones[i].equals(nombre)) return i;
            }
            return -1;
        }

        public String clasificar(String voto) {
            if (voto.equals("")) return "BLANCO";
            if (buscar(voto) >= 0) return voto;
            return "NULO";
        }

        public void anotar(String voto, String anotacion) {
            System.out.println("Secretario canta: " +
                (voto.equals("") ? "EN BLANCO" : voto));

            int posicion = buscar(anotacion);
            if (posicion == -1) posicion = buscar("NULO");

            votos[posicion]++;
            System.out.println("Presidente anota: " + opciones[posicion]);
        }

        public void corregir(String incorrecto, String correcto) {
            int a = buscar(incorrecto);
            int b = buscar(correcto);

            if (a >= 0 && b >= 0 && votos[a] > 0) {
                votos[a]--;
                votos[b]++;
                System.out.println("Recuento corregido.");
            }
        }

        public void mostrar() {
            System.out.println("\n===== PIZARRA =====");
            for (int i = 0; i < opciones.length; i++) {
                System.out.println(opciones[i] + ": " + votos[i]);
            }
        }

        public void proclamar() {
            int maximo = 0;
            int ganador = -1;
            boolean empate = false;

            for (int i = 0; i < candidatos; i++) {
                if (votos[i] > maximo) {
                    maximo = votos[i];
                    ganador = i;
                    empate = false;
                } else if (votos[i] == maximo && maximo > 0) {
                    empate = true;
                }
            }

            System.out.println("\n===== PROCLAMACION =====");

            if (ganador == -1) {
                System.out.println("Ningun candidato ha recibido votos.");
            } else if (empate) {
                System.out.println("Empate a " + maximo + " votos:");
                for (int i = 0; i < candidatos; i++) {
                    if (votos[i] == maximo) System.out.println(opciones[i]);
                }
            } else {
                System.out.println("Ganador: " + opciones[ganador]);
            }
        }
    }

    public static void main(String[] args) {
        Lista presentes = new Lista();

        presentes.insertar("Ana");
        presentes.insertar("Bruno");
        presentes.insertar("Carla");
        presentes.insertar("Diego");
        presentes.insertar("Elena");
        presentes.insertar("Fabio");
        presentes.insertar("Gina");

        System.out.println("===== PRESENCIA =====");
        presentes.mostrar();

        presentes.eliminar("Diego");
        presentes.insertar("Hugo");

        Lista candidaturas = new Lista();
        proponer(candidaturas, presentes, "Ana");
        proponer(candidaturas, presentes, "Bruno");
        proponer(candidaturas, presentes, "Carla");
        candidaturas.eliminar("Carla");
        proponer(candidaturas, presentes, "Diego");

        String[] candidatos = candidaturas.convertirArray();

        Lista votantes = new Lista();
        Pila papeletas = new Pila();
        Pizarra pizarra = new Pizarra(candidatos);

        System.out.println("\n===== VOTACION =====");
        votar(papeletas, votantes, presentes, "Ana", "Ana");
        votar(papeletas, votantes, presentes, "Bruno", "Bruno");
        votar(papeletas, votantes, presentes, "Elena", "Ana");
        votar(papeletas, votantes, presentes, "Fabio", "");
        votar(papeletas, votantes, presentes, "Gina", "Bruno");
        votar(papeletas, votantes, presentes, "Hugo", "Batman");
        votar(papeletas, votantes, presentes, "Diego", "Ana");
        votar(papeletas, votantes, presentes, "Ana", "Bruno");

        System.out.println("\n===== RECUENTO =====");
        boolean error = false;

        while (!papeletas.estaVacia()) {
            String voto = papeletas.desapilar();
            String anotacion = pizarra.clasificar(voto);

            if (voto.equals("Ana") && !error) {
                anotacion = "Bruno";
                error = true;
                System.out.println("Error de anotacion.");
            }

            pizarra.anotar(voto, anotacion);
        }

        pizarra.corregir("Bruno", "Ana");
        pizarra.mostrar();

        int abstencion = presentes.cantidad() - votantes.cantidad();
        System.out.println("\nAbstencion: " + abstencion);

        pizarra.proclamar();
    }

    private static void proponer(Lista candidaturas, Lista presentes,
                                 String alumno) {
        if (!presentes.contiene(alumno)) {
            System.out.println("Candidatura rechazada: " + alumno);
        } else {
            candidaturas.insertar(alumno);
            System.out.println("Candidatura aceptada: " + alumno);
        }
    }

    private static void votar(Pila papeletas, Lista votantes,
                              Lista presentes, String alumno, String voto) {
        if (!presentes.contiene(alumno)) {
            System.out.println("Voto rechazado: " + alumno + " no esta presente.");
        } else if (votantes.contiene(alumno)) {
            System.out.println("Voto rechazado: " + alumno + " ya ha votado.");
        } else {
            papeletas.apilar(voto);
            votantes.insertarOrdenado(alumno);
            System.out.println(alumno + " vota.");
        }
    }
}