package druzhytskyi.edu.uu.labs.lab2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class ReciprocalArraySumTask extends RecursiveAction {


    public ReciprocalArraySumTask(int startIndexInclusive, int endIndexExclusive, double[] input) {
        this.startIndexInclusive = startIndexInclusive;
        this.endIndexExclusive = endIndexExclusive;
        this.input = input;
    }

    private final int startIndexInclusive;
    private final int endIndexExclusive;
    private final double[] input;
    private double value;

    public double getValue() {
        return value;
    }

    @Override
    protected void compute() {
        value = 0;
        for(int i = startIndexInclusive; i < endIndexExclusive; i++){
            value += 1 / input[i];
        }
    }



}


