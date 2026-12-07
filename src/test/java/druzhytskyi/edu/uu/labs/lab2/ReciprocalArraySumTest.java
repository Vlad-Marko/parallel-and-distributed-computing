package druzhytskyi.edu.uu.labs.lab2;

import java.util.Random;
import junit.framework.TestCase;


public class ReciprocalArraySumTest extends TestCase {

    private static final int REPEATS = 60;

    private static int getNCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    private double[] createArray(final int n) {
        final double[] input = new double[n];
        final Random rand = new Random(314);
        for (int i = 0; i < n; i++) {
            double val = rand.nextInt(100);
            while (val == 0.0) {
                val = rand.nextInt(100);
            }
            input[i] = val;
        }
        return input;
    }

    private double seqArraySum(final double[] input) {
        double sum = 0.0;
        for (double value : input) {
            sum += 1.0 / value;
        }
        return sum;
    }

    private void verifyParallelArraySum(final double[] input, final boolean useManyTaskVersion, final int nTasks) {
        final double expected = seqArraySum(input);
        final double actual;
        if (useManyTaskVersion) {
            actual = ReciprocalArraySum.parManyTaskArraySum(input, nTasks);
        } else {
            assertEquals(2, nTasks);
            actual = ReciprocalArraySum.parArraySum(input);
        }

        final double error = Math.abs(actual - expected);
        final String msg = String.format(
                "Невідповідність для N=%d: очікувалось=%f, отримано=%f, похибка=%f",
                input.length, expected, actual, error
        );
        assertTrue(msg, error < 1E-2);
    }

    private double parTestHelper(final int n, final boolean useManyTaskVersion, final int nTasks) {
        final double[] input = createArray(n);
        verifyParallelArraySum(input, useManyTaskVersion, nTasks);

        final long seqStart = System.currentTimeMillis();
        for (int r = 0; r < REPEATS; r++) {
            seqArraySum(input);
        }
        final long seqEnd = System.currentTimeMillis();

        final long parStart = System.currentTimeMillis();
        for (int r = 0; r < REPEATS; r++) {
            if (useManyTaskVersion) {
                ReciprocalArraySum.parManyTaskArraySum(input, nTasks);
            } else {
                assertEquals(2, nTasks);
                ReciprocalArraySum.parArraySum(input);
            }
        }
        final long parEnd = System.currentTimeMillis();

        final long seqTime = seqEnd - seqStart;
        final long parTime = parEnd - parStart;
        final double speedup = (parTime == 0) ? 1.0 : ((double) seqTime / (double) parTime);

        System.out.println("-- Sequential Execution Time: " + seqTime + " ms");
        System.out.println("-- Parallel Execution Time:   " + parTime + " ms");
        System.out.println("-- Speedup:                   " + speedup + "x\n");
        return speedup;
    }

    public void testParSimpleTwoMillion() {
        System.out.println("===== testParSimpleTwoMillion =====");
        final double minSpeedup = 1.0;
        final double speedup = parTestHelper(2_000_000, false, 2);
        assertTrue("Очікувалось прискорення >= " + minSpeedup + "x, але отримано " + speedup + "x",
                speedup >= minSpeedup);
    }

    public void testParSimpleTwoHundredMillion() {
        System.out.println("===== testParSimpleTwoHundredMillion =====");
        final double minSpeedup = 1.0;
        final double speedup = parTestHelper(200_000_000, false, 2);
        assertTrue("Очікувалось прискорення >= " + minSpeedup + "x, але отримано " + speedup + "x",
                speedup >= minSpeedup);
    }

    public void testParManyTaskTwoMillion() {
        System.out.println("===== testParManyTaskTwoMillion =====");
        final int nCores = getNCores();
        final double minSpeedup = nCores * 0.15;
        final double speedup = parTestHelper(2_000_000, true, nCores);
        assertTrue("Очікувалось прискорення > " + minSpeedup + "x, але отримано " + speedup + "x",
                speedup > minSpeedup);
    }

    public void testParManyTaskTwoHundredMillion() {
        System.out.println("===== testParManyTaskTwoHundredMillion =====");
        final int nCores = getNCores();
        final double minSpeedup = nCores * 0.25;
        final double speedup = parTestHelper(200_000_000, true, nCores);
        assertTrue("Очікувалось прискорення > " + minSpeedup + "x, але отримано " + speedup + "x",
                speedup > minSpeedup);
    }
}