import java.util.Scanner;

public class Task1JaggedPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] pyramid = new int[n][];
        int value = 1;

        for (int i = 0; i < n; i++) {
            pyramid[i] = new int[i + 1];
            for (int j = 0; j < pyramid[i].length; j++) {
                pyramid[i][j] = value++;
            }
        }

        int size = pyramid.length;
        for (int i = 0; i < size; i++) {
            for (int s = 0; s < size - i - 1; s++) {
                System.out.print("  ");
            }
            for (int j = 0; j < pyramid[i].length; j++) {
                System.out.printf("%3d ", pyramid[i][j]);
            }
            System.out.println();
        }

        System.out.println();

        for (int i = size - 1; i >= 0; i--) {
            int rowIndexFromTop = size - 1 - i;
            for (int s = 0; s < size - rowIndexFromTop - 1; s++) {
                System.out.print("  ");
            }
            for (int j = 0; j < pyramid[i].length; j++) {
                System.out.printf("%3d ", pyramid[i][j]);
            }
            System.out.println();
        }
    }
}
