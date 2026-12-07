package druzhytskyi.edu.uu.labs.lab2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StudentAnalytics {

    public double averageAgeOfEnrolledStudentsImperative(final Student[] studentArray) {
        final List<Student> activeStudents = new ArrayList<>();
        for (Student s : studentArray) {
            if (s.checkIsCurrent()) {
                activeStudents.add(s);
            }
        }
        if (activeStudents.isEmpty()) {
            return 0.0;
        }
        double ageSum = 0.0;
        for (Student s : activeStudents) {
            ageSum += s.getAge();
        }
        return ageSum / activeStudents.size();
    }

    public double averageAgeOfEnrolledStudentsParallelStream(final Student[] studentArray) {
        return Stream.of(studentArray)
                .parallel()
                .filter(Student::checkIsCurrent)
                .mapToDouble(Student::getAge)
                .average()
                .orElse(0.0);
    }

    public String mostCommonFirstNameOfInactiveStudentsImperative(final Student[] studentArray) {
        final Map<String, Integer> nameCounts = new HashMap<>();
        for (Student s : studentArray) {
            if (!s.checkIsCurrent()) {
                nameCounts.merge(s.getFirstName(), 1, Integer::sum);
            }
        }

        String mostCommon = null;
        int maxCount = -1;
        for (Map.Entry<String, Integer> entry : nameCounts.entrySet()) {
            if (mostCommon == null || entry.getValue() > maxCount) {
                mostCommon = entry.getKey();
                maxCount = entry.getValue();
            }
        }
        return mostCommon;
    }

    public String mostCommonFirstNameOfInactiveStudentsParallelStream(final Student[] studentArray) {
        return Stream.of(studentArray)
                .parallel()
                .filter(s -> !s.checkIsCurrent())
                .map(Student::getFirstName)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .parallelStream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public int countNumberOfFailedStudentsOlderThan20Imperative(final Student[] studentArray) {
        int count = 0;
        for (Student s : studentArray) {
            if (!s.checkIsCurrent() && s.getAge() > 20 && s.getGrade() < 65) {
                count++;
            }
        }
        return count;
    }

    public int countNumberOfFailedStudentsOlderThan20ParallelStream(final Student[] studentArray) {
        return (int) Stream.of(studentArray)
                .parallel()
                .filter(s -> !s.checkIsCurrent() && s.getAge() > 20 && s.getGrade() < 65)
                .count();
    }
}