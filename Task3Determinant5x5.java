import java.util.Scanner;

public class Task3Determinant5x5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 5;
        int[][] matrixInt = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrixInt[i][j] = sc.nextInt();
            }
        }

        double[][] matrix = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = matrixInt[i][j];
            }
        }

        double det = determinant(matrix);
        System.out.println(det);
    }

    private static double determinant(double[][] m) {
        int n = m.length;

        if (n == 1) {
            return m[0][0];
        }
        if (n == 2) {
            return m[0][0] * m[1][1] - m[0][1] * m[1][0];
        }

        double det = 0.0;
        for (int col = 0; col < n; col++) {
            double[][] sub = minor(m, 0, col);
            double sign = (col % 2 == 0) ? 1.0 : -1.0;
            det += sign * m[0][col] * determinant(sub);
        }
        return det;
    }

    private static double[][] minor(double[][] m, int rowToRemove, int colToRemove) {
        int n = m.length;
        double[][] sub = new double[n - 1][n - 1];

        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == rowToRemove) {
                continue;
            }
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == colToRemove) {
                    continue;
                }
                sub[r][c] = m[i][j];
                c++;
            }
            r++;
        }
        return sub;
    }
}
