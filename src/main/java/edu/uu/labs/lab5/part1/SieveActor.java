package edu.uu.labs.lab5.part1;

import edu.rice.pcdp.Actor;
import edu.rice.pcdp.PCDP;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public final class SieveActor extends Sieve {
    @Override
    public int countPrimes(final int limit) {
        if (limit < 2) {
            return 0;
        }


    final AtomicInteger totalPrimes = new AtomicInteger(1);
    final CountDownLatch latch = new CountDownLatch(1);
    PCDP.finish(() -> {
        final SieveActorActor firstActor = new SieveActorActor(2,totalPrimes,latch);
        for (int i = 3; i <= limit; i++) {
            firstActor.send(i);
        }
        firstActor.send(0);
    });

    try {
        latch.await();
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
    return totalPrimes.get();
}

public static final class SieveActorActor extends Actor {

    private final int prime;
    private SieveActorActor nextActor;
    private final AtomicInteger totalPrimes;
    private final CountDownLatch latch;

    public SieveActorActor(final int prime,
                           final AtomicInteger totalPrimes,
                           final CountDownLatch latch) {
        this.prime = prime;
        this.totalPrimes = totalPrimes;
        this.latch = latch;
        this.nextActor = null;
    }
    @Override
    public void process(final Object msg) {
        final int candidate = (Integer) msg;
        if (candidate <= 0) {
            if (nextActor != null) {
                nextActor.send(msg);
            } else {
                latch.countDown();
            }
        } else {
            if (candidate % prime != 0) {
                if (nextActor != null) {
                    nextActor.send(msg);
                } else {
                    totalPrimes.incrementAndGet();
                    nextActor = new SieveActorActor(candidate, totalPrimes, latch);
                }
            }
        }
    }
    }
}





