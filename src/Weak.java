import java.util.*;

public class Weak {
    public static boolean weak(int[][] matrix) {
        int n = matrix.length;

        if (n == 0){
            return true;
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        visited[0] = true;
        queue.add(0);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int i = 0; i < n; i++) {
                if (!visited[i] && (matrix[current][i] == 1 || matrix[i][current] == 1)) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }

        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[][] graph1 = {
                {0,1,0,0},
                {0,0,1,0},
                {0,0,0,1},
                {1,0,0,0}
        };

        System.out.println(weak(graph1)); // true


        int[][] graph2 = {
                {0,1,0,0},
                {0,0,0,0},
                {0,0,0,1},
                {0,0,0,0}
        };

        System.out.println(weak(graph2)); // false

        int[][] graph3 = {{0}};

        System.out.println(weak(graph3));// true
    }

}
