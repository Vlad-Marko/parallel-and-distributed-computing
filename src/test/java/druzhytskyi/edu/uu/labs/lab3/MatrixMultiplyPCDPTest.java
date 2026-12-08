package druzhytskyi.edu.uu.labs.lab3;

import java.util.Random;
import junit.framework.TestCase;

public class MatrixMultiplyPCDPTest extends TestCase {

    private static final int REPEATS = 10;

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
                assertEquals(msg, ref[i][j], output[i][j], 1E-6);
            }
        }
    }

    private void runBenchmark(final int n) {
        final double[][] a = createMatrix(n);
        final double[][] b = createMatrix(n);
        final double[][] refC = new double[n][n];
        final double[][] parC = new double[n][n];
        final double[][] chunkedC = new double[n][n];


        MatrixMultiplyPCDP.seqMatrixMultiply(a, b, refC, n);
        MatrixMultiplyPCDP.parMatrixMultiply(a, b, parC, n);
        MatrixMultiplyPCDP.parMatrixMultiplyChunked(a, b, chunkedC, n);

        checkResult(refC, parC, n);
        checkResult(refC, chunkedC, n);


        long start = System.nanoTime();
        for (int r = 0; r < REPEATS; r++) {
            MatrixMultiplyPCDP.seqMatrixMultiply(a, b, refC, n);
        }
        final double seqMs = (System.nanoTime() - start) / 1_000_000.0 / REPEATS;

        start = System.nanoTime();
        for (int r = 0; r < REPEATS; r++) {
            MatrixMultiplyPCDP.parMatrixMultiply(a, b, parC, n);
        }
        final double parMs = (System.nanoTime() - start) / 1_000_000.0 / REPEATS;

        start = System.nanoTime();
        for (int r = 0; r < REPEATS; r++) {
            MatrixMultiplyPCDP.parMatrixMultiplyChunked(a, b, chunkedC, n);
        }
        final double chunkedMs = (System.nanoTime() - start) / 1_000_000.0 / REPEATS;

        final double speedupParVsSeq = seqMs / parMs;
        final double speedupChunkedVsSeq = seqMs / chunkedMs;
        final double speedupChunkedVsPar = parMs / chunkedMs;

        System.out.printf("===== Matrix %dx%d (Cores: %d) =====%n", n, n, getNCores());
        System.out.printf("1. Sequential (forseq2d):             %.2f ms%n", seqMs);
        System.out.printf("2. Parallel (forall2d):               %.2f ms (Speedup vs seq: %.2fx, %+.1f%%)%n",
                parMs, speedupParVsSeq, (speedupParVsSeq - 1.0) * 100.0);
        System.out.printf("3. Parallel Chunked (forall2dChunked): %.2f ms (Speedup vs seq: %.2fx, %+.1f%%)%n",
                chunkedMs, speedupChunkedVsSeq, (speedupChunkedVsSeq - 1.0) * 100.0);
        System.out.printf("-> Chunked vs Unchunked (forall2d):   %.2fx faster (%+.1f%%)%n%n",
                speedupChunkedVsPar, (speedupChunkedVsPar - 1.0) * 100.0);

        assertTrue("Expected forall2dChunked to be faster than sequential", speedupChunkedVsSeq > 1.0);
    }

    public void testMatrix512x512() {
        runBenchmark(512);
    }

    public void testMatrix768x768() {
        runBenchmark(768);
    }
}