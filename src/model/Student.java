package model;

import java.io.Serializable;

public class Student implements Serializable {

    private int id;
    private String name;
    private double score;

    public Student(int id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getGrade() {
        if(score >= 90) return "A+";
        if(score >= 80) return "A";
        if(score >= 70) return "B";
        if(score >= 60) return "C";
        if(score >= 50) return "D";
        return "F";
    }

    public String getStatus() {
        return score >= 50 ? "PASS" : "FAIL";
    }
}