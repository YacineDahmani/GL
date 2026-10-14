package school;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private double gpa;
    private List<Course> enrolledCourses;

    public Student(String id, String fullName, String passwordHash, double gpa) {
        super(id, fullName, passwordHash);
        this.gpa = gpa;
        this.enrolledCourses = new ArrayList<>();
    }

    public void enroll(Course course) {
        if (course != null && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Student | GPA: " + gpa);
    }
}