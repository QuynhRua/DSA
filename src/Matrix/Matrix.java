package Matrix;

import java.util.Random;

public class Matrix {
    int n;
    int[][] A = new int[n][n];
    int[][] B = new int[n][n];

    // Tao ma tran bat ki
    public void input(int[][] matrix) {
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = r.nextInt();
            }
        }
    }

    // Tinh tong 2 ma tran
    public int[][] sum() {
        int[][] sum = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum[i][j] = A[i][j] + B[i][j];
            }
        }
        return sum;
    }

    // Tinh tich 2 ma tran
    public int[][] product() {
        int[][] product = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                product[i][j] = 0;
                for (int k = 0; k < n; k++) {
                    product[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return product;
    }
}
