package org.example.Mapping.ManyToMany;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Project {
    @Id
    @Column(name = "proj_id")
    private int projectId;
    @Column(name = "project_name")
    private String ProjectName;

    @ManyToMany(mappedBy = "projects")
    List<Employee> employees;

    public Project(int projectId, String projectName, List<Employee> employees) {
        this.projectId = projectId;
        ProjectName = projectName;
        this.employees = employees;
    }

    public Project() {
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return ProjectName;
    }

    public void setProjectName(String projectName) {
        ProjectName = projectName;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
