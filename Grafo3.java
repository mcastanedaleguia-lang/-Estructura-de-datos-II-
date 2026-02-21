import java.util.*;

public class Grafo3 {
    private Map<String, List<String>> grafo;

    public Grafo3() {
        grafo = new HashMap<>();
    }

    // Agregar vértice
    public void agregarVertice(String v) {
        grafo.putIfAbsent(v, new ArrayList<>());
    }

    // Agregar arista (no dirigida)
    public void agregarArista(String origen, String destino) {
        grafo.get(origen).add(destino);
        grafo.get(destino).add(origen);
    }

    // Mostrar lista de adyacencia
    public void mostrarGrafo() {
        System.out.println("Lista de Adyacencia:");
        for (String v : grafo.keySet()) {
            System.out.println(v + " -> " + grafo.get(v));
        }
    }

    // DFS (recursivo)
    public void dfs(String inicio, Set<String> visitados) {
        if (visitados.contains(inicio)) return;
        visitados.add(inicio);
        System.out.print(inicio + " ");
        for (String vecino : grafo.get(inicio)) {
            dfs(vecino, visitados);
        }
    }

    // BFS (iterativo con cola)
    public void bfs(String inicio) {
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();
        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            System.out.print(actual + " ");
            for (String vecino : grafo.get(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
    }

    // Método principal para probar
    public static void main(String[] args) {
        Grafo3 grafo = new Grafo3();

        // Agregar vértices
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        // Agregar aristas: A–B, A–C, B–D
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");

        // Mostrar grafo
        grafo.mostrarGrafo();

        // Probar DFS
        System.out.println("\nRecorrido DFS desde A:");
        grafo.dfs("A", new HashSet<>());

        // Probar BFS
        System.out.println("\n\nRecorrido BFS desde A:");
        grafo.bfs("A");
    }
}
