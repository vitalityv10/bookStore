package com.vintoniak.utils;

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
            return  configuration.buildSessionFactory();
        } catch (Exception e){
//log.
            throw new RuntimeException("Fail to build Hibernate SessionFactory");
        }
    }

    public static SessionFactory getSession() {
        return sessionFactory;
    }
}
