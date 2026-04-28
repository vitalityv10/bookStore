package com.vintoniak.dao;

import com.vintoniak.model.Book;
import com.vintoniak.utils.TransactionUtil;

public class BookDao extends Dao<Book, Long>{
    public BookDao(Class entityClass,
                   TransactionUtil transactionUtil) {
        super(entityClass, transactionUtil);
    }
}
