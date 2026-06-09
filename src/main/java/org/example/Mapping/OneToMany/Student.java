package org.example.Mapping.OneToMany;

import jakarta.persistence.*;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity(name = "students")
@Table(name="students")
public class Student {

    @Id
    @Column(name = "s_id")
    private int Student_id;
    private String name;
    @OneToMany(mappedBy = "student",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<Subject> subjects;

    public Student(int student_id, String name, List<Subject> subjects) {
        Student_id = student_id;
        this.name = name;
        this.subjects = subjects;
    }

    public Student() {
    }

    public int getStudent_id() {
        return Student_id;
    }

    public void setStudent_id(int student_id) {
        Student_id = student_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }
}
