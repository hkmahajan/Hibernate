package org.example.Mapping.OneToMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Subject {
    @Id
    private int subject_id;
    private String subject;
    @ManyToOne
    private Student student;

    public Subject(int subject_id, String subject,Student student) {
        this.subject_id = subject_id;
        this.subject = subject;
        this.student=student;
    }

    public Subject() {
    }

    public int getSubject_id() {
        return subject_id;
    }

    public void setSubject_id(int subject_id) {
        this.subject_id = subject_id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
