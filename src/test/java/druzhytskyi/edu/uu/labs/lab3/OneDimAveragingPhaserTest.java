package druzhytskyi.edu.uu.labs.lab3;

import junit.framework.TestCase;

public class OneDimAveragingPhaserTest extends TestCase {

    private static final int N_ITERATIONS = 40_000;

    private static int getNCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    private double[] createArray(final int n, final int iterations) {
        final double[] input = new double[n + 2];
        int index = n + 1;
        while (index > 0) {
            input[index] = 1.0;
            index -= (iterations / 4);
        }
        return input;
    }

    private void checkResult(final double[] ref, final double[] output) {
        for (int i = 0; i < ref.length; i++) {
            final String msg = "Mismatch on output at element " + i;
            assertEquals(msg, ref[i], output[i]);
        }
    }

    private double parTestHelper(final int n, final int nTasks) {
        final double[] myNew = createArray(n, N_ITERATIONS);
        final double[] myVal = createArray(n, N_ITERATIONS);
        final double[] myNewRef = createArray(n, N_ITERATIONS);
        final double[] myValRef = createArray(n, N_ITERATIONS);

        long barrierTotalTime = 0;
        long fuzzyTotalTime = 0;

        for (int r = 0; r < 3; r++) {
            final long barrierStartTime = System.currentTimeMillis();
            OneDimAveragingPhaser.runParallelBarrier(N_ITERATIONS, myNew, myVal, n, nTasks);
            final long barrierEndTime = System.currentTimeMillis();

            final long fuzzyStartTime = System.currentTimeMillis();
            OneDimAveragingPhaser.runParallelFuzzyBarrier(N_ITERATIONS, myNewRef, myValRef, n, nTasks);
            final long fuzzyEndTime = System.currentTimeMillis();

            if (N_ITERATIONS % 2 == 0) {
                checkResult(myNew, myNewRef);
            } else {
                checkResult(myVal, myValRef);
            }

            barrierTotalTime += (barrierEndTime - barrierStartTime);
            fuzzyTotalTime += (fuzzyEndTime - fuzzyStartTime);
        }

        return (double) barrierTotalTime / (double) fuzzyTotalTime;
    }

    public void testFuzzyBarrier() {
        final double expected = 1.05;
        final double speedup = parTestHelper(2 * 1024 * 1024, getNCores());
        final String errMsg = String.format(
                "It was expected that the fuzzy barrier parallel implementation would run %fx faster than the barrier implementation, but it only achieved %fx speedup",
                expected, speedup
        );
        assertTrue(errMsg, speedup >= expected);

        final String successMsg = String.format(
                "Fuzzy barrier parallel implementation ran %fx faster than the barrier implementation",
                speedup
        );
        System.out.println(successMsg);
    }
}