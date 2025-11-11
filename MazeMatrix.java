package Assesment;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MazeMatrix {
    static class Point {
        int x, y, dist;
        Point(int x, int y, int dist) {
            this.x = x;
            this.y = y;
            this.dist = dist;
        }
    }


    private static final int[] rowNum = {-1, 0, 0, 1};
    private static final int[] colNum = {0, -1, 1, 0};


    private static boolean isValid(int row, int col, int[][] maze) {
        return (row >= 0) && (row < maze.length) && (col >= 0) && (col < maze[0].length) && (maze[row][col] == 1);
    }


    public static int shortestPath(int[][] maze, Point src, Point dest) {

        if (maze[src.x][src.y] == 0 || maze[dest.x][dest.y] == 0) {
            return -1;
        }

        boolean[][] visited = new boolean[maze.length][maze[0].length];
        visited[src.x][src.y] = true;

        Queue<Point> q = new LinkedList<>();
        q.add(new Point(src.x, src.y, 0));

        while (!q.isEmpty()) {
            Point curr = q.poll();


            if (curr.x == dest.x && curr.y == dest.y) {
                return curr.dist;
            }


            for (int i = 0; i < 4; i++) {
                int row = curr.x + rowNum[i];
                int col = curr.y + colNum[i];


                if (isValid(row, col, maze) && !visited[row][col]) {
                    visited[row][col] = true;
                    q.add(new Point(row, col, curr.dist + 1));
                }
            }
        }


        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the dimensions of the maze (n m): ");
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] maze = new int[n][m];
        System.out.println("Enter the maze matrix (0 for walls, 1 for paths): ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                maze[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the source coordinates (x y): ");
        int srcX = sc.nextInt();
        int srcY = sc.nextInt();
        System.out.println("Enter the destination coordinates (x y): ");
        int destX = sc.nextInt();
        int destY = sc.nextInt();

        Point src = new Point(srcX, srcY, 0);
        Point dest = new Point(destX, destY, 0);

        int result = shortestPath(maze, src, dest);
        if (result != -1) {
            System.out.println("The shortest path has " + result + " steps.");
        } else {
            System.out.println("No path exists from source to destination.");
        }
    }
}