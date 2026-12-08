package druzhytskyi.edu.uu.labs.lab3;

import static edu.rice.pcdp.PCDP.forall2d;
import static edu.rice.pcdp.PCDP.forall2dChunked;
import static edu.rice.pcdp.PCDP.forseq2d;

public final class MatrixMultiplyPCDP {

    private MatrixMultiplyPCDP() {
    }


    public static void seqMatrixMultiply(final double[][] a,
                                         final double[][] b,
                                         final double[][] c,
                                         final int n) {
        forseq2d(0, n - 1, 0, n - 1, (i, j) -> {
            double sum = 0.0;
            for (int k = 0; k < n; k++) {
                sum += a[i][k] * b[k][j];
            }
            c[i][j] = sum;
        });
    }


    public static void parMatrixMultiply(final double[][] a,
                                         final double[][] b,
                                         final double[][] c,
                                         final int n) {
        forall2d(0, n - 1, 0, n - 1, (i, j) -> {
            double sum = 0.0;
            for (int k = 0; k < n; k++) {
                sum += a[i][k] * b[k][j];
            }
            c[i][j] = sum;
        });
    }


    public static void parMatrixMultiplyChunked(final double[][] a,
                                                final double[][] b,
                                                final double[][] c,
                                                final int n) {
        forall2dChunked(0, n - 1, 0, n - 1, (i, j) -> {
            double sum = 0.0;
            for (int k = 0; k < n; k++) {
                sum += a[i][k] * b[k][j];
            }
            c[i][j] = sum;
        });
    }
}