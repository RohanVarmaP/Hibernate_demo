package com.rohan;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Students s1=new Students();
        s1.setStudent_id(1);
        s1.setStudent_name("rani");
        s1.setStudent_class("10A");

        //using Hibernate to save the object and connect it to db
        Configuration config=new Configuration();
        config.addAnnotatedClass(com.rohan.Students.class);
        config.configure("hibernate.cfg.xml");
        SessionFactory factory=config.buildSessionFactory();
        Session session=factory.openSession();
        session.persist(s1);
    }
}
