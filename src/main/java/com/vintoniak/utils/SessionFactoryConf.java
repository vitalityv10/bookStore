package com.vintoniak.utils;

import com.vintoniak.model.Book;
import com.vintoniak.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionFactoryConf {
    private static final SessionFactory sessionFactory = buildSessionFactory();
    private static SessionFactory buildSessionFactory() {
        try{
            //log
            Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
            configuration.addAnnotatedClass(User.class);
            configuration.addAnnotatedClass(Book.class);
            return  configuration.buildSessionFactory();
        } catch (Throwable e){
            System.err.println("Initial SessionFactory creation failed." + e);
            e.printStackTrace();
            throw new RuntimeException("Fail to build Hibernate SessionFactory");
        }
    }

    public static SessionFactory getSession() {
        return sessionFactory;
    }
}
