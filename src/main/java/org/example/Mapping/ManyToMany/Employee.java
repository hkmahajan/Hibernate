package org.example.Mapping.ManyToMany;

import jakarta.persistence.*;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Employee {

    @Id
    @Column(name = "emp_id")
    private int employeeId;
    @Column(name = "emp_name")
    private String employeeName;

    @ManyToMany
    @JoinTable(name = "emp_poj" ,
            joinColumns = { @JoinColumn(name = "eid")},
            inverseJoinColumns = {@JoinColumn(name = "pid")}
    )
    private List<Project> projects;

    public Employee(int employeeId, String employeeName, List<Project> projects) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.projects = projects;
    }

    public Employee() {
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
