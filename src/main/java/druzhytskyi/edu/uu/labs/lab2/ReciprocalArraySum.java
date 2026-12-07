package druzhytskyi.edu.uu.labs.lab2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class ReciprocalArraySum {


    public ReciprocalArraySum() {


    }


    private static int getChunkSize(final int nChunks, final int nElements){
        return (nChunks + nElements - 1) / nChunks;

    }


    private static int getChunkStartInclusive(final int chunk, final int nChunks, final int nElements){
        final int chunkSize = getChunkSize(nChunks, nElements);
        return chunk * chunkSize;
    }
    private static int getChunkEndExclusive(final int chunk, final int nChunks, final int nElements){
        final int chunkSize = getChunkSize(nChunks, nElements);

        final int end = (chunk + 1) * chunkSize;
        if(end > nElements){
            return nElements;
        }else {
            return end;
        }
    }


    static double parArraySum(final double[] input) {
        assert input.length % 2 == 0;
        int mid = input.length /2;
        ReciprocalArraySumTask left = new ReciprocalArraySumTask(0, mid, input);
        ReciprocalArraySumTask right = new ReciprocalArraySumTask(mid, input.length, input);

        ForkJoinPool pool  = new ForkJoinPool(2);
        pool.invoke(new RecursiveAction() {
            @Override
            protected void compute() {
                invokeAll(left, right);
            }
        });
        return left.getValue() + right.getValue();
    }


    static double parManyTaskArraySum(final double[] input, final int numTasks){
        List<ReciprocalArraySumTask> tasks = new ArrayList<>(numTasks);

        for (int i = 0; i < numTasks; i++){
            int start = getChunkStartInclusive(i,numTasks,input.length);
            int end = getChunkEndExclusive(i, numTasks, input.length);
            tasks.add(new ReciprocalArraySumTask(start, end, input));
        }
        ForkJoinPool pool = new ForkJoinPool(numTasks);

        pool.invoke(new RecursiveAction() {
            @Override
            protected void compute() {
                invokeAll(tasks);
            }
        });
        double sum = 0;
        for (ReciprocalArraySumTask task : tasks){
            sum += task.getValue();
        }
        return sum;
    }
}
