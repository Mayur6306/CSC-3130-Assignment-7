public class EveryPath {

    public static void cycle(int[][] graph) {

        for (int i = 0; i < graph.length; i++) {

            int[] path = new int[4];
            path[0] = i;

            dfs(graph, i, i, path, 1);
        }
    }

    private static void dfs(int[][] graph, int start, int current, int[] path, int depth) {

        if (depth == 4) {
            if (graph[current][start] == 1) {
                System.out.print("[");

                for (int i = 0; i < 4; i++) {
                    System.out.print(path[i] + ", ");
                }

                System.out.println(start + "]");
            }
            return;
        }

        for (int next = 0; next < graph.length; next++) {
            if (graph[current][next] != 0 && notInPath(next, path, depth)) {

                path[depth] = next;
                dfs(graph, start, next, path, depth + 1);
            }
        }
    }

    public static boolean notInPath(int vertex, int[] path, int depth) {

        for (int i = 0; i < depth; i++) {
            if (path[i] == vertex) {
                return false;
            }
        }

        return true;
    }


    public static void main(String[] args) {

        int[][] graph = {
                {0,1,0,0},
                {0,0,1,0},
                {0,0,0,1},
                {1,0,0,0}
        };

        cycle(graph);
    }
}