import java.util.*;

public class GrafoLista1  {
    private Map<String, List<String>> grafo;

    public GrafoLista1() {
        grafo = new HashMap<>();
    }

    // Agregar vértice
    public void agregarVertice(String v) {
        if (!grafo.containsKey(v)) {
            grafo.put(v, new ArrayList<>());
        }
    }

    // Agregar arista (no dirigida)
    public void agregarArista(String origen, String destino) {
        if (grafo.containsKey(origen) && grafo.containsKey(destino)) {
            grafo.get(origen).add(destino);
            grafo.get(destino).add(origen); // porque es no dirigido
        }
    }

    // Mostrar lista de adyacencia
    public void mostrarGrafo() {
        System.out.println("Lista de Adyacencia:");
        for (String v : grafo.keySet()) {
            System.out.println(v + " -> " + grafo.get(v));
        }
    }

    // Método principal para probar
    public static void main(String[] args) {
        GrafoLista1 grafo = new GrafoLista1();

        // Agregar vértices
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        // Agregar aristas
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");

        // Mostrar grafo
        grafo.mostrarGrafo();
    }
}
