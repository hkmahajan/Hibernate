package org.example;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Embeddable {
    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory =  configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();

        Certificate certificate = new Certificate("BCA","4 Years");
        Student student = new Student(121,"Rakhi","Risod",certificate);

        Certificate certificate1 = new Certificate("CSE","4 Years");
        Student student1 = new Student(122,"Sejal","Solapur",certificate1);

        Transaction transaction = session.beginTransaction();
        session.persist(student);
        session.persist(student1);

        transaction.commit();


        session.close();
        sessionFactory.close();
    }
}
