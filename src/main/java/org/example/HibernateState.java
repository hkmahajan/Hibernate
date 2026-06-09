package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateState {
    public static void main(String[] args) {
        //Hibernate Object states
        //Transient
        //Persistent
        //Detached
        //Removed

        SessionFactory sessionFactory =  new Configuration().configure().buildSessionFactory();

        Student student = new Student();
        student.setId(101);
        student.setName("harsh");
        student.setCity("pune");
        student.setCertificate(new Certificate("JAVA","6 Months"));

        //student object state --> Transient state

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(student);
        //student Object state --> Persistent state -->(session,database)
        student.setName("Anjali");

        transaction.commit();
        session.close();

        //student Object state --> Detached state

        student.setName("Rakhi");
        System.out.println(student.getName());

        Session session1 = sessionFactory.openSession();
        Transaction transaction1 = session1.beginTransaction();
        Student student1 = session1.get(Student.class,101);
        session1.remove(student1);

        //student object state --> Removed

        transaction1.commit();
        session1.close();
        sessionFactory.close();



    }
}
