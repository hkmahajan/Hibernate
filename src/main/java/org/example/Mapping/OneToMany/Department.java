package org.example.Mapping.OneToMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.List;

@Entity
public class Department {

    @Id
    private int dept_id;
    private String dept_name;
    private List<Student> students;
    private List<Subject> subjects;


}
