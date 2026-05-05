package com.vintoniak.dao;

import com.vintoniak.utils.SessionFactoryConf;
import com.vintoniak.utils.TransactionUtil;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public abstract class Dao<T, D extends Number>
        implements Crud<T, D> {
    private Class<T> entityClass;
    protected TransactionUtil transactionUtil;

    public Dao(Class<T> entityClass, TransactionUtil transactionUtil) {
        this.entityClass = entityClass;
        this.transactionUtil = transactionUtil;
    }


    @Override
    public Optional<T> get(D d) {
        try(Session session = SessionFactoryConf.getSession().openSession()){
            return Optional.ofNullable(session.get(entityClass, d));
        }
    }

    @Override
    public T save(T t) {
        return transactionUtil.executeTransaction(session -> {
            T savedEntity = (T) session.merge(t);
            session.flush();
            return savedEntity;
        });
    }

    @Override
    public void delete(D d ) {
        transactionUtil.executeTransaction(session -> {
            T entity = session.get(entityClass, d);
            session.remove(entity);
        });
    }

    @Override
    public T update(T t) {
        return transactionUtil.executeTransaction(session -> {
           return session.merge(t);
        });
    }

    @Override
    public List<T> getAll() {
        try (Session session = SessionFactoryConf.getSession().openSession()) {
            return session
                    .createQuery("from " + entityClass.getSimpleName(), entityClass)
                    .list();
        }
    }
}
