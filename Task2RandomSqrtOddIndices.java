import java.util.Scanner;
import java.util.Random;

public class Task2RandomSqrtOddIndices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        double[][] a = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = random.nextDouble() * 100.0;
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i % 2 != 0 || j % 2 != 0) {
                    a[i][j] = Math.sqrt(a[i][j]);
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%8.3f ", a[i][j]);
            }
            System.out.println();
        }
    }
}
