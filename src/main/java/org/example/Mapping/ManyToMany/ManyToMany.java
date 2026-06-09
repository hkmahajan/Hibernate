package org.example.Mapping.ManyToMany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class ManyToMany {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();


        Employee employee1 = new Employee();
        Employee employee2 = new Employee();

        employee1.setEmployeeId(101);
        employee1.setEmployeeName("Harsh");
        employee2.setEmployeeId(102);
        employee2.setEmployeeName("Anjali");

        Project project1 = new Project();
        Project project2 = new Project();

        project1.setProjectId(201);
        project1.setProjectName("Netflix");
        project2.setProjectId(202);
        project2.setProjectName("Youtube");

        List<Employee> employees = new ArrayList<>();
        employees.add(employee1);
        employees.add(employee2);

        List<Project> harshProjects = new ArrayList<>();
        harshProjects.add(project1);
        harshProjects.add(project2);

        employee1.setProjects(harshProjects);

        List<Project> anjaliProjects = new ArrayList<>();
        anjaliProjects.add(project2);

        employee2.setProjects(anjaliProjects);

        List<Employee> netflixEmployees = new ArrayList<>();
        netflixEmployees.add(employee1);

        project1.setEmployees(netflixEmployees);

        List<Employee> youtubeEmployees = new ArrayList<>();
        youtubeEmployees.add(employee1);
        youtubeEmployees.add(employee2);

        project2.setEmployees(youtubeEmployees);

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        for (Employee e : employees){
            session.persist(e);
        }
        for (Project p : harshProjects){
            session.persist(p);
        }
        for (Project p : anjaliProjects){
            session.persist(p);
        }

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
