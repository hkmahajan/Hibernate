package org.example.Mapping.OneToOne;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOne {
    public static void main(String[] args) {

        //configuration
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        //Object creation
        Question question = new Question();
        question.setQuestion_id(1001);
        question.setQuestion("What is java?");

        Answer answer = new Answer();
        answer.setAnswer_id(2001);
        answer.setAnswer("Java is programming language.");
        question.setAnswer(answer);
        answer.setQuestion(question);

        Question question1 = new Question();
        question1.setQuestion_id(1002);
        question1.setQuestion("What is JDBC?");

        Answer answer1 = new Answer();
        answer1.setAnswer_id(2002);
        answer1.setAnswer("JDBC is a API used to communicate with database.");
        question1.setAnswer(answer1);
        answer1.setQuestion(question1);

        //session created
        Session session = sessionFactory.openSession();
        //Transaction begins
        Transaction transaction = session.beginTransaction();

        //Saving
        session.persist(question);
        session.persist(question1);
        session.persist(answer);
        session.persist(answer1);

        //commit
        transaction.commit();

        //fetching
        Question question2 = session.get(Question.class,1002);
        System.out.println(question2.getQuestion());
        System.out.println(question2.getAnswer().getAnswer());

        session.close();
        sessionFactory.close();
    }
}
