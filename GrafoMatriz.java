import java.util.*;

public class GrafoMatriz {
    private List<String> vertices;   // Lista de vértices
    private int[][] matriz;          // Matriz de adyacencia

    public GrafoMatriz() {
        vertices = new ArrayList<>();
        matriz = new int[0][0];
    }

    // Agregar un vértice
    public void agregarVertice(String v) {
        if (!vertices.contains(v)) {
            vertices.add(v);
            int n = vertices.size();
            int[][] nuevaMatriz = new int[n][n];

            // Copiar datos de la matriz anterior
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1; j++) {
                    nuevaMatriz[i][j] = matriz[i][j];
                }
            }
            matriz = nuevaMatriz;
        }
    }

    // Agregar una arista (no dirigida)
    public void agregarArista(String origen, String destino) {
        int i = vertices.indexOf(origen);
        int j = vertices.indexOf(destino);

        if (i != -1 && j != -1) {
            matriz[i][j] = 1;
            matriz[j][i] = 1; // porque es no dirigido
        }
    }

    // Mostrar la matriz de adyacencia
    public void mostrarMatriz() {
        System.out.println("Matriz de Adyacencia:");
        System.out.print("   ");
        for (String v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (int i = 0; i < matriz.length; i++) {
            System.out.print(vertices.get(i) + " ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(" " + matriz[i][j]);
            }
            System.out.println();
        }
    }

    // Método principal para probar
    public static void main(String[] args) {
        GrafoMatriz grafo = new GrafoMatriz();

        // Agregar vértices
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        // Agregar aristas
        grafo.agregarArista("A", "B");
        grafo.agregarArista("B", "C");
        grafo.agregarArista("C", "D");
        grafo.agregarArista("D", "A");

        // Mostrar matriz
        grafo.mostrarMatriz();
    }
}
