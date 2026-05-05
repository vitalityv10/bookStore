package com.vintoniak.utils;

import lombok.Getter;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.function.Consumer;
import java.util.function.Function;

public class TransactionUtil {
    private static final TransactionUtil INSTANCE = new TransactionUtil();

    public static TransactionUtil getInstance() {
        return INSTANCE;
    }

    public void executeTransaction(Consumer<Session> action) {
        Transaction transaction = null;
        try(Session session = SessionFactoryConf.getSession().openSession()){
            transaction = session.getTransaction();
            transaction.begin();

            action.accept(session);

            transaction.commit();
        }catch(HibernateException e) {
            if(transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    public <T> T executeTransaction(Function<Session, T> action) {
        Transaction transaction = null;
        try(Session session = SessionFactoryConf.getSession().openSession()){
            transaction = session.getTransaction();
            transaction.begin();

            T res = action.apply(session);
            transaction.commit();
            return res;
        }catch(HibernateException e) {
            if(transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
}
