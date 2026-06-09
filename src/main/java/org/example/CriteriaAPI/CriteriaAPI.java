package org.example.CriteriaAPI;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.Student;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class CriteriaAPI {
    public static void main(String[] args) {
        Session session = new Configuration().configure().buildSessionFactory().openSession();

        CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

        CriteriaQuery<Student> criteriaQuery = criteriaBuilder.createQuery(Student.class);

        Root<Student> root = criteriaQuery.from(Student.class);

        criteriaQuery.select(root);

        List<Student> students = session.createQuery(criteriaQuery).getResultList();

        for (Student s : students){
            System.out.println(s);
        }


    }
}
