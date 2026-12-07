package druzhytskyi.edu.uu.labs.lab2;

import java.util.Random;
import junit.framework.TestCase;

public class StudentAnalyticsTest extends TestCase {

    private static final int REPEATS = 10;
    private static final String[] FIRST_NAMES = {"Sanjay", "Yunming", "John", "Vivek", "Shams", "Max"};
    private static final String[] LAST_NAMES = {"Chatterjee", "Zhang", "Smith", "Sarkar", "Imam", "Grossman"};

    private static int getNCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    private Student[] generateStudentData() {
        final int nStudents = 2_000_000;
        final int nCurrentStudents = 60_000;
        final Student[] students = new Student[nStudents];
        final Random rand = new Random(123);

        for (int i = 0; i < nStudents; i++) {
            final String firstName = FIRST_NAMES[rand.nextInt(FIRST_NAMES.length)];
            final String lastName = LAST_NAMES[rand.nextInt(LAST_NAMES.length)];
            final double age = rand.nextDouble() * 100.0;
            final int grade = 1 + rand.nextInt(100);
            final boolean isCurrent = i < nCurrentStudents;
            students[i] = new Student(firstName, lastName, age, grade, isCurrent);
        }
        return students;
    }

    private double averageAgeOfEnrolledStudentsHelper(final int repeats) {
        final Student[] students = generateStudentData();
        final StudentAnalytics analytics = new StudentAnalytics();

        final double expected = analytics.averageAgeOfEnrolledStudentsImperative(students);
        final long seqStart = System.currentTimeMillis();
        for (int r = 0; r < repeats; r++) {
            analytics.averageAgeOfEnrolledStudentsImperative(students);
        }
        final long seqEnd = System.currentTimeMillis();

        final double actual = analytics.averageAgeOfEnrolledStudentsParallelStream(students);
        final double error = Math.abs(actual - expected);
        assertTrue("Очікувалось " + expected + ", але отримано " + actual + " (похибка " + error + ")",
                error < 1E-5);

        final long parStart = System.currentTimeMillis();
        for (int r = 0; r < repeats; r++) {
            analytics.averageAgeOfEnrolledStudentsParallelStream(students);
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

    public void testAverageAgeOfEnrolledStudents() {
        averageAgeOfEnrolledStudentsHelper(1);
    }

    public void testAverageAgeOfEnrolledStudentsPerf() {
        final double speedup = averageAgeOfEnrolledStudentsHelper(REPEATS);
        assertTrue("Очікувалось прискорення > 1.2x, але отримано " + speedup + "x", speedup > 1.2);
    }

    private double mostCommonFirstNameOfInactiveStudentsHelper(final int repeats) {
        final Student[] students = generateStudentData();
        final StudentAnalytics analytics = new StudentAnalytics();

        final String expected = analytics.mostCommonFirstNameOfInactiveStudentsImperative(students);
        final long seqStart = System.currentTimeMillis();
        for (int r = 0; r < repeats; r++) {
            analytics.mostCommonFirstNameOfInactiveStudentsImperative(students);
        }
        final long seqEnd = System.currentTimeMillis();

        final String actual = analytics.mostCommonFirstNameOfInactiveStudentsParallelStream(students);
        assertEquals("Невідповідність у найпопулярнішому імені", expected, actual);

        final long parStart = System.currentTimeMillis();
        for (int r = 0; r < repeats; r++) {
            analytics.mostCommonFirstNameOfInactiveStudentsParallelStream(students);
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

    public void testMostCommonFirstNameOfInactiveStudents() {
        mostCommonFirstNameOfInactiveStudentsHelper(1);
    }

    public void testMostCommonFirstNameOfInactiveStudentsPerf() {
        final int nCores = getNCores();
        final double speedup = mostCommonFirstNameOfInactiveStudentsHelper(REPEATS);
        final double minSpeedup = nCores * 0.5;
        assertTrue("Очікувалось прискорення >= " + minSpeedup + "x, але отримано " + speedup + "x",
                speedup >= minSpeedup);
    }

    private double countNumberOfFailedStudentsOlderThan20Helper(final int repeats) {
        final Student[] students = generateStudentData();
        final StudentAnalytics analytics = new StudentAnalytics();

        final int expected = analytics.countNumberOfFailedStudentsOlderThan20Imperative(students);
        final long seqStart = System.currentTimeMillis();
        for (int r = 0; r < repeats; r++) {
            analytics.countNumberOfFailedStudentsOlderThan20Imperative(students);
        }
        final long seqEnd = System.currentTimeMillis();

        final int actual = analytics.countNumberOfFailedStudentsOlderThan20ParallelStream(students);
        assertEquals("Невідповідність у кількості студентів", expected, actual);

        final long parStart = System.currentTimeMillis();
        for (int r = 0; r < repeats; r++) {
            analytics.countNumberOfFailedStudentsOlderThan20ParallelStream(students);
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

    public void testCountNumberOfFailedStudentsOlderThan20() {
        countNumberOfFailedStudentsOlderThan20Helper(1);
    }

    public void testCountNumberOfFailedStudentsOlderThan20Perf() {
        final double speedup = countNumberOfFailedStudentsOlderThan20Helper(REPEATS);
        assertTrue("Очікувалось прискорення > 1.2x, але отримано " + speedup + "x", speedup > 1.2);
    }
}