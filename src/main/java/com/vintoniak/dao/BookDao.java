package com.vintoniak.dao;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.hibernate.HibernateQueryFactory;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.vintoniak.model.Book;
import com.vintoniak.model.QBook;
import com.vintoniak.utils.TransactionUtil;

import java.util.List;

public class BookDao extends Dao<Book, Long>{
    public BookDao(Class entityClass) {
        super(entityClass, TransactionUtil.getInstance());
    }

    public List<Book> findFiltered(String query, String category, int offset, int limit) {
        return transactionUtil.executeTransaction(session -> {
            JPAQueryFactory queryFactory = new JPAQueryFactory(session);
            QBook qBook = QBook.book;

            BooleanBuilder predicate = new BooleanBuilder();

            if (query != null && !query.isEmpty()) {
                predicate.and(qBook.title.containsIgnoreCase(query)
                        .or(qBook.author.containsIgnoreCase(query)));
            }

            if (category != null && !category.isEmpty()) {
                predicate.and(qBook.category.eq(category));
            }

            return queryFactory.selectFrom(qBook)
                    .where(predicate)
                    .offset(offset)
                    .limit(limit)
                    .fetch();
        });
    }

    public long countFiltered(String query, String category) {
        return transactionUtil.executeTransaction(session -> {
            JPAQueryFactory queryFactory = new JPAQueryFactory(session);
            QBook qBook = QBook.book;
            BooleanBuilder predicate = new BooleanBuilder();

            if (query != null && !query.isEmpty()) {
                predicate.and(qBook.title.containsIgnoreCase(query).or(qBook.author.containsIgnoreCase(query)));
            }
            if (category != null && !category.isEmpty()) {
                predicate.and(qBook.category.eq(category));
            }

            return queryFactory.selectFrom(qBook).where(predicate).fetchCount();
        });
    }

}
