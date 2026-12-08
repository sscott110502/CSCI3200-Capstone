package graph;

import java.util.*;

public class DFS {

    private int vertices;
    private LinkedList<Integer>[] adjacencyList;

    public DFS(int vertices) {

        this.vertices = vertices;

        adjacencyList = new LinkedList[vertices];

        for(int i=0;i<vertices;i++) {
            adjacencyList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int source, int destination) {
        adjacencyList[source].add(destination);
    }

    public void dfs(int vertex, boolean[] visited) {

        visited[vertex] = true;

        System.out.print(vertex + " ");

        for (int neighbor : adjacencyList[vertex]) {

            if (!visited[neighbor]) {

                dfs(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {

        DFS graph = new DFS(6);

        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(1,4);
        graph.addEdge(2,5);

        boolean[] visited = new boolean[6];

        System.out.println("DFS Traversal:");

        graph.dfs(0, visited);
    }
}