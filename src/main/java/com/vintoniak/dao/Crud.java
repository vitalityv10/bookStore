package com.vintoniak.dao;

import java.util.List;
import java.util.Optional;

public interface Crud<T, D extends Number> {
    Optional<T> get(D d);
    T save (T t);
    void delete(D d);
    T update(T t);
    List<T> getAll();
}
