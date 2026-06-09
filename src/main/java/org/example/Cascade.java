package org.example;

import org.example.Mapping.OneToMany.Student;
import org.example.Mapping.OneToMany.Subject;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class Cascade {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        Student student = new Student();
        student.setStudent_id(15);
        student.setName("Paru");

        List<Subject> subjects = new ArrayList<>();
        subjects.add(new Subject(115,"Physic",student));
        subjects.add(new Subject(116,"Match",student));
        subjects.add(new Subject(117,"Chemistry",student));
        student.setSubjects(subjects);

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(student);

        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
