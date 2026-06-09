package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Teacher {
    private String teacherName;
    @Id
    private int teacherId;
    private String subject;
    private String Department;

    public Teacher(String teacherName, int teacherId, String subject, String department) {
        this.teacherName = teacherName;
        this.teacherId = teacherId;
        this.subject = subject;
        Department = department;
    }

    public Teacher() {

    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    @Override
    public String toString() {
        return "Teacher Name: "+this.teacherName+" ID: "+this.teacherId+" Subject: "+this.subject+" Department: "+this.Department;
    }
}
