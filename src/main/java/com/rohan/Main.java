package com.rohan;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        //create and add
//        Students s1=new Students();
//        s1.setStudent_id(4);
//        s1.setStudent_name("ramesh");
//        s1.setStudent_class("10A");

//        using Hibernate to save the object and connect it to db
//        Configuration config=new Configuration();
//        config.addAnnotatedClass(com.rohan.Students.class);
//        config.configure("hibernate.cfg.xml");
        //all the above in a single line
//        SessionFactory factory=new Configuration()
//                .addAnnotatedClass(com.rohan.Students.class)
//                .configure("hibernate.cfg.xml")
//                .buildSessionFactory();
//        Session session=factory.openSession();
//        Transaction transaction=session.beginTransaction();
//        session.persist(s1);
//        transaction.commit();
//        session.close();
//        factory.close();


        //fetch
//        SessionFactory factory=new Configuration()
//                .addAnnotatedClass(com.rohan.Students.class)
//                .configure("hibernate.cfg.xml")
//                .buildSessionFactory();
//        Session session=factory.openSession();
////        Transaction transaction=session.beginTransaction();//only required for update ad add
//        Students s=session.find(Students.class,4);
////        transaction.commit();
//        session.close();
//        factory.close();
//        System.out.println("Roll no: "+s.getStudent_id()+", Name: "+s.getStudent_name()+", Class: "+s.getStudent_class()+".");

        //update a row
        Students s1=new Students();
        s1.setStudent_id(4);
        s1.setStudent_name("ramesh");
        s1.setStudent_class("10A");

        using Hibernate to save the object and connect it to db
        Configuration config=new Configuration();
        config.addAnnotatedClass(com.rohan.Students.class);
        config.configure("hibernate.cfg.xml");
        all the above in a single line
        SessionFactory factory=new Configuration()
                .addAnnotatedClass(com.rohan.Students.class)
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
        Session session=factory.openSession();
        Transaction transaction=session.beginTransaction();
        session.persist(s1);
        transaction.commit();
        session.close();
        factory.close();
    }
}
