import java.util.ArrayList;

public class DrawGraph {

    public static void draw(String s) {

        ArrayList<String> vertices = new ArrayList<>();
        String current = "";

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == ' ') {
                vertices.add(current);
                current = "";
            }
            else {
                current += s.charAt(i);
            }
        }

        vertices.add(current);
        int n = vertices.size();
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {

            int right = (2 * i + 1) % n;
            int left = (2 * i + 2) % n;
            matrix[i][right] = 1;
            matrix[i][left] = 1;
        }

        System.out.print("     ");

        for (int i = 0; i < n; i++) {
            System.out.print(vertices.get(i) + " ");
        }

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.print(vertices.get(i) + " ");

            if (vertices.get(i).length() < 4) {
                System.out.print(" ");
            }

            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "   ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        draw("ANT CUN BOG AMA DC TOL SAN");
    }
}