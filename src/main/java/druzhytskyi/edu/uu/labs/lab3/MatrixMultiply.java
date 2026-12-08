package druzhytskyi.edu.uu.labs.lab3;

import java.util.stream.IntStream;

public class MatrixMultiply {

    private MatrixMultiply() {
    }

    public static void seqMatrixMultiply(final double[][] a,
                                         final double[][] b,
                                         final double[][] c,
                                         final int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                c[i][j] = 0.0;
                for (int k = 0; k < n; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
    }

    public static void parMatrixMultiply(final double[][] a,
                                         final double[][] b,
                                         final double[][] c,
                                         final int n) {

        final double[][] bt = new double[n][n];
        IntStream.range(0, n).parallel().forEach(i -> {
            for (int j = 0; j < n; j++) {
                bt[i][j] = b[j][i];
            }
        });


        IntStream.range(0, n).parallel().forEach(i -> {
            for (int j = 0; j < n; j++) {
                double sum = 0.0;
                for (int k = 0; k < n; k++) {
                    sum += a[i][k] * bt[j][k];
                }
                c[i][j] = sum;
            }
        });
    }
}