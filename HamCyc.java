package Classwork;

import java.util.Scanner;
import java.util.Arrays;

public class HamCyc {

    private int V, pathCount;
    private int[] path;
    private int[][] graph;

    public void findHamiltonianCycle(int[][] g) {
        V = g.length;
        path = new int[V];
        Arrays.fill(path, -1);
        graph = g;

        path[0] = 0;
        pathCount = 1;

        if (!solve(0)) {
            System.out.println("No solution");
        } else {
            printPath();
        }
    }

    private boolean solve(int position) {
        if (pathCount == V) {
            if (graph[path[position - 1]][path[0]] == 1) {
                return true;
            } else {
                return false;
            }
        }

        for (int vertex = 1; vertex < V; vertex++) {
            if (isValid(vertex, position)) {
                path[position] = vertex;
                pathCount++;

                if (solve(position + 1)) {
                    return true;
                }

                path[position] = -1;
                pathCount--;
            }
        }

        return false;
    }

    private boolean isValid(int vertex, int position) {
        if (graph[path[position - 1]][vertex] == 0) {
            return false;
        }

        for (int i = 0; i < position; i++) {
            if (path[i] == vertex) {
                return false;
            }
        }

        return true;
    }

    private void printPath() {
        System.out.print("Hamiltonian Cycle: ");
        for (int i = 0; i < V; i++) {
            System.out.print(path[i] + " ");
        }
        System.out.println(path[0]);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of vertices:");
        int vertices = scanner.nextInt();
        int[][] graph = new int[vertices][vertices];

        System.out.println("Enter the adjacency matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                graph[i][j] = scanner.nextInt();
            }
        }

        HamCyc hamiltonian = new HamCyc();
        hamiltonian.findHamiltonianCycle(graph);
    }
}