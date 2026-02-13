package com.vintoniak.dao;

import com.vintoniak.model.User;
import com.vintoniak.utils.SessionFactoryConf;
import com.vintoniak.utils.TransactionUtil;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.Objects;
import java.util.Optional;

public class UserDao extends Dao<User, Long> {
    public UserDao(Class<User> entityClass,
                   TransactionUtil transactionUtil) {
        super(entityClass, transactionUtil);
    }


    public Optional<User> getBy(Object value, String field) {
        try (Session session = SessionFactoryConf.getSession().openSession()) {

            String hql = String.format("from User where %s = :value", field);
            return session.createQuery(hql, User.class)
                    .setParameter("value", value)
                    .uniqueResultOptional();
        }
    }

//    public Optional<User> getByUsername(String username) {
//        try (Session session = SessionFactoryConf.getSession().openSession()){
//            return session.createQuery("from User where username=:username")
//                    .setParameter("username", username)
//                    .uniqueResultOptional();
//        }
//    }
//
//    public Optional<User> getByEmail(String email) {
//        try (Session session = SessionFactoryConf.getSession().openSession()){
//            return session.createQuery("from User where username=:username")
//                    .setParameter("email", email)
//                    .uniqueResultOptional();
//        }
//}
}

