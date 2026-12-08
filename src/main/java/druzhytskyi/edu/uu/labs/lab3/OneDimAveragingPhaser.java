package druzhytskyi.edu.uu.labs.lab3;

import java.util.concurrent.Phaser;

public class OneDimAveragingPhaser {

    private OneDimAveragingPhaser() {
    }

    public static void runSequential(final int iterations,
                                     final double[] myNew,
                                     final double[] myVal,
                                     final int n) {
        double[] next = myNew;
        double[] curr = myVal;

        for (int iter = 0; iter < iterations; iter++) {
            for (int j = 1; j <= n; j++) {
                next[j] = (curr[j - 1] + curr[j + 1]) / 2.0;
            }
            double[] tmp = curr;
            curr = next;
            next = tmp;
        }
    }

    public static void runParallelBarrier(final int iterations,
                                          final double[] myNew,
                                          final double[] myVal,
                                          final int n,
                                          final int tasks) {
        final Phaser ph = new Phaser(0);
        ph.bulkRegister(tasks);

        final Thread[] threads = new Thread[tasks];
        for (int ii = 0; ii < tasks; ii++) {
            final int i = ii;
            threads[ii] = new Thread(() -> {
                double[] threadPrivateMyVal = myVal;
                double[] threadPrivateMyNew = myNew;

                final int chunkSize = (n + tasks - 1) / tasks;
                final int left = (i * chunkSize) + 1;
                int right = (left + chunkSize) - 1;
                if (right > n) {
                    right = n;
                }

                for (int iter = 0; iter < iterations; iter++) {
                    for (int j = left; j <= right; j++) {
                        threadPrivateMyNew[j] = (threadPrivateMyVal[j - 1] + threadPrivateMyVal[j + 1]) / 2.0;
                    }
                    ph.arriveAndAwaitAdvance();

                    final double[] temp = threadPrivateMyNew;
                    threadPrivateMyNew = threadPrivateMyVal;
                    threadPrivateMyVal = temp;
                }
            });
            threads[ii].start();
        }

        for (int ii = 0; ii < tasks; ii++) {
            try {
                threads[ii].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void runParallelFuzzyBarrier(final int iterations,
                                               final double[] myNew,
                                               final double[] myVal,
                                               final int n,
                                               final int tasks) {
        final Phaser ph = new Phaser(0);
        ph.bulkRegister(tasks);

        final Thread[] threads = new Thread[tasks];
        for (int ii = 0; ii < tasks; ii++) {
            final int i = ii;
            threads[ii] = new Thread(() -> {
                double[] threadPrivateMyVal = myVal;
                double[] threadPrivateMyNew = myNew;

                final int chunkSize = (n + tasks - 1) / tasks;
                final int left = (i * chunkSize) + 1;
                int right = (left + chunkSize) - 1;
                if (right > n) {
                    right = n;
                }

                for (int iter = 0; iter < iterations; iter++) {
                    final int currentPhase = ph.getPhase();

                    if (left <= right) {
                        threadPrivateMyNew[left] = (threadPrivateMyVal[left - 1] + threadPrivateMyVal[left + 1]) / 2.0;
                        if (right > left) {
                            threadPrivateMyNew[right] = (threadPrivateMyVal[right - 1] + threadPrivateMyVal[right + 1]) / 2.0;
                        }
                    }

                    ph.arrive();

                    for (int j = left + 1; j < right; j++) {
                        threadPrivateMyNew[j] = (threadPrivateMyVal[j - 1] + threadPrivateMyVal[j + 1]) / 2.0;
                    }

                    ph.awaitAdvance(currentPhase);

                    final double[] temp = threadPrivateMyNew;
                    threadPrivateMyNew = threadPrivateMyVal;
                    threadPrivateMyVal = temp;
                }
            });
            threads[ii].start();
        }

        for (int ii = 0; ii < tasks; ii++) {
            try {
                threads[ii].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}