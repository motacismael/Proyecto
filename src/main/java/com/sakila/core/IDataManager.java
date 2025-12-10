package com.sakila.core;

import java.sql.SQLException;
import java.util.List;

/**
 * Interface genérica para operaciones CRUD.
 */
public interface IDataManager<T extends Entity> {

    int post(T entity) throws SQLException;

    T get(int id) throws SQLException;

    List<T> get() throws SQLException;

    List<T> get(String fieldName, Object value) throws SQLException;

    boolean put(T entity) throws SQLException;

    boolean delete(int id) throws SQLException; // Soft delete

    void reload() throws SQLException;

    int size();
}
