package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Fetch {
    public static void main(String[] args) {

        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();

        //get-student - 101
        Student student = session.get(Student.class,101);
        System.out.println(student);

        //load-student - 104
        Student student1 = session.load(Student.class,104);
        System.out.println(student1);

        //get - address
        Address address = session.get(Address.class,102);
        System.out.println(address);

        //load - address
        Address address1 = session.load(Address.class,1);
        System.out.println(address1);

        session.close();
        sessionFactory.close();
    }
}
