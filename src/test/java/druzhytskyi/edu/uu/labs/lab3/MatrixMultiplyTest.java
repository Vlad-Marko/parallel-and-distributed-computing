package druzhytskyi.edu.uu.labs.lab3;

import java.util.Random;
import junit.framework.TestCase;

public class MatrixMultiplyTest extends TestCase {

    private static final int REPEATS = 20;

    private static int getNCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    private double[][] createMatrix(final int n) {
        final double[][] input = new double[n][n];
        final Random rand = new Random(314);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                input[i][j] = rand.nextInt(100);
            }
        }
        return input;
    }

    private void checkResult(final double[][] ref, final double[][] output, final int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                final String msg = "Error detected on cell (" + i + "," + j + ")";
                assertEquals(msg, ref[i][j], output[i][j]);
            }
        }
    }

    private double parTestHelper(final int n) {
        final double[][] a = createMatrix(n);
        final double[][] b = createMatrix(n);
        final double[][] c = new double[n][n];
        final double[][] refC = new double[n][n];

        MatrixMultiply.seqMatrixMultiply(a, b, refC, n);
        MatrixMultiply.parMatrixMultiply(a, b, c, n);
        checkResult(refC, c, n);

        final long seqStartTime = System.currentTimeMillis();
        for (int r = 0; r < REPEATS; r++) {
            MatrixMultiply.seqMatrixMultiply(a, b, refC, n);
        }
        final long seqEndTime = System.currentTimeMillis();

        final long parStartTime = System.currentTimeMillis();
        for (int r = 0; r < REPEATS; r++) {
            MatrixMultiply.parMatrixMultiply(a, b, c, n);
        }
        final long parEndTime = System.currentTimeMillis();

        final long seqTime = (seqEndTime - seqStartTime) / REPEATS;
        final long parTime = (parEndTime - parStartTime) / REPEATS;
        final double speedup = (parTime == 0) ? 1.0 : ((double) seqTime / (double) parTime);

        System.out.println("-- Sequential Execution Time: " + seqTime + " ms");
        System.out.println("-- Parallel Execution Time:   " + parTime + " ms");
        System.out.println("-- Speedup:                   " + speedup + "x\n");
        return speedup;
    }

    public void testPar512x512() {
        final int nCores = getNCores();
        final double speedup = parTestHelper(512);
        final double minimalExpectedSpeedup = nCores * 0.5;
        final String errMsg = String.format(
                "It was expected that the parallel implementation would run at least %fx faster, but it only achieved %fx speedup",
                minimalExpectedSpeedup, speedup
        );
        assertTrue(errMsg, speedup > minimalExpectedSpeedup);
    }

    public void testPar768x768() {
        final int nCores = getNCores();
        final double speedup = parTestHelper(768);
        final double minimalExpectedSpeedup = nCores * 0.2;
        final String errMsg = String.format(
                "It was expected that the parallel implementation would run at least %fx faster, but it only achieved %fx speedup",
                minimalExpectedSpeedup, speedup
        );
        assertTrue(errMsg, speedup >= minimalExpectedSpeedup);
    }
}