package service;

import model.Student;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public double getAverage() {

        if(students.isEmpty())
            return 0;

        double total = 0;

        for(Student s : students)
            total += s.getScore();

        return total / students.size();
    }

    public double getHighest() {

        if(students.isEmpty())
            return 0;

        double max = students.get(0).getScore();

        for(Student s : students)
            max = Math.max(max, s.getScore());

        return max;
    }

    public double getLowest() {

        if(students.isEmpty())
            return 0;

        double min = students.get(0).getScore();

        for(Student s : students)
            min = Math.min(min, s.getScore());

        return min;
    }

    public Student getTopper() {

        if(students.isEmpty())
            return null;

        Student topper = students.get(0);

        for(Student s : students) {
            if(s.getScore() > topper.getScore())
                topper = s;
        }

        return topper;
    }

    public void setStudents(
            ArrayList<Student> students
    ) {
        this.students = students;
    }
}