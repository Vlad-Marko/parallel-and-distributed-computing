package edu.uu.labs.lab5.part1;

import junit.framework.TestCase;

public class SieveTest extends TestCase {
    static final double expectedScalability = 1.55;

    private static int getNCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    private static long driver(final int limit, final int ref) {
        new SieveActor().countPrimes(limit); // warmup
        System.gc();
        new SieveActor().countPrimes(limit); // warmup
        System.gc();
        new SieveActor().countPrimes(limit); // warmup
        System.gc();

        final long parStart = System.currentTimeMillis();
        final int parCount = new SieveActor().countPrimes(limit);
        final long parElapsed = System.currentTimeMillis() - parStart;

        assertEquals("Mismatch in computed number of primes for limit " + limit, ref, parCount);
        return parElapsed;
    }

    public void testActorSieveOneHundredThousand() throws InterruptedException {
        // Your code is here
    }


    public void testActorSieveTwoHundredThousand() throws InterruptedException {
        // Your code is here
    }
}
