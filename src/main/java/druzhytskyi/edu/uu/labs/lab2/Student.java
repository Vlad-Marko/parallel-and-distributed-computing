package druzhytskyi.edu.uu.labs.lab2;

public class Student {

    private final String firstName;
    private final String lastName;
    private final double age;
    private final int grade;
    private final boolean isCurrent;

    public Student(final String firstName,
                   final String lastName,
                   final double age,
                   final int grade,
                   final boolean isCurrent) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.grade = grade;
        this.isCurrent = isCurrent;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getAge() {
        return age;
    }

    public int getGrade() {
        return grade;
    }

    public boolean checkIsCurrent() {
        return isCurrent;
    }
}