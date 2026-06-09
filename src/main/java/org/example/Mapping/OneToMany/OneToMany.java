package org.example.Mapping.OneToMany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class OneToMany {
    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    /*    Student student = new Student();
        student.setStudent_id(101);
        student.setName("Harsh");

        Subject subject = new Subject();
        subject.setSubject_id(1);
        subject.setSubject("Chemistry");
        subject.setStudent(student);

        Subject subject1 = new Subject();
        subject1.setSubject_id(2);
        subject1.setSubject("Physics");
        subject1.setStudent(student);

        Subject subject2 = new Subject();
        subject2.setSubject_id(3);
        subject2.setSubject("Math");
        subject2.setStudent(student);

        List<Subject> subjects = new ArrayList<>();
        subjects.add(subject);
        subjects.add(subject1);
        subjects.add(subject2);

        student.setSubjects(subjects);*/

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

  /*      session.persist(student);
        for (Subject s : subjects) {
            session.persist(s);
        }*/

        //fetching

        Student student3 = session.get(Student.class,101);
        System.out.println(student3.getName());

        for(Subject subject4 : student3.getSubjects()){
            System.out.println(subject4.getSubject());
        }


        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}
