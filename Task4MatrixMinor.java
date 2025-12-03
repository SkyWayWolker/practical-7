import java.util.Scanner;
import java.util.Random;

public class Task4MatrixMinor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int n = sc.nextInt();

        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(19) - 9;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%6.1f ", matrix[i][j]);
            }
            System.out.println();
        }

        int row = sc.nextInt() - 1;
        int col = sc.nextInt() - 1;

        if (row < 0 || row >= n || col < 0 || col >= n) {
            return;
        }

        double[][] minorMatrix = minor(matrix, row, col);
        System.out.println();

        for (int i = 0; i < minorMatrix.length; i++) {
            for (int j = 0; j < minorMatrix[i].length; j++) {
                System.out.printf("%6.1f ", minorMatrix[i][j]);
            }
            System.out.println();
        }

        double minorValue = determinant(minorMatrix);
        System.out.println();
        System.out.println(minorValue);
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
