package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Date;


public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Project Started...");

//      Creating Session Factory
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();


        //Creating Student Object
        Student student = new Student(103,"Neha","Pune",new Certificate());
        System.out.println(student);

        //Creating teacher Object
        Teacher teacher = new Teacher("Rashami",101,"TOC","CSE");
        System.out.println(teacher);

        //Creating Address Object
        Address address = new Address();
        address.setStreet("street 1");
        address.setCity("pune");
        address.setIs_open(true);
        address.setDate(new Date());
        address.setX(123.235);

        //Inserting Image
/*        try {
            FileInputStream fileInputStream = new FileInputStream("C:\\Users\\hkmah\\Downloads\\NarendraModiji-Abstract.png");
            byte[] data = new byte[fileInputStream.available()];
            fileInputStream.read(data);
            address.setImage(data);

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }*/


        //Creating Session
        Session session = sessionFactory.openSession();
        //String Transaction
        Transaction transaction = session.beginTransaction();

        session.save(teacher);
        session.save(student);
        session.save(address);
        transaction.commit();
        System.out.println("Done");

        session.close();
    }
}