package com.sakila.manager;

import com.sakila.core.Entity;
import com.sakila.core.IDataManager;
import com.sakila.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase base para todos los gestores de entidades.
 */
public abstract class BaseManager<T extends Entity> implements IDataManager<T> {

    protected List<T> entities;
    protected DatabaseManager dbManager;

    public BaseManager() {
        this.entities = new ArrayList<>();
        this.dbManager = DatabaseManager.getInstance();
    }

    protected abstract T mapResultSetToEntity(ResultSet rs) throws SQLException;

    protected abstract String getEntityName();

    protected abstract String getTableName();

    protected String getIdColumnName() {
        return getTableName() + "_id";
    }

    @Override
    public T get(int id) throws SQLException {
        for (T entity : entities) {
            if (entity.getId() == id && entity.isActive()) {
                return entity;
            }
        }

        String sql = "SELECT * FROM " + getTableName() + " WHERE " + getIdColumnName() + " = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    T entity = mapResultSetToEntity(rs);
                    if (entity.isActive() && !entities.contains(entity)) {
                        entities.add(entity);
                    }
                    return entity;
                }
            }
        }

        return null;
    }

    @Override
    public List<T> get() throws SQLException {
        return entities.stream()
                .filter(Entity::isActive)
                .collect(Collectors.toList());
    }

    @Override
    public List<T> get(String fieldName, Object value) throws SQLException {
        return entities.stream()
                .filter(Entity::isActive)
                .collect(Collectors.toList());
    }

    @Override
    public boolean delete(int id) throws SQLException {
        T entity = get(id);
        if (entity == null) {
            return false;
        }

        entity.setActive(false);
        return put(entity);
    }

    @Override
    public void reload() throws SQLException {
        entities.clear();

        String sql = "SELECT * FROM " + getTableName();

        try (Connection conn = dbManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                T entity = mapResultSetToEntity(rs);
                entities.add(entity);
            }

            System.out.println("✅ " + getEntityName() + " cargados: " + entities.size());
        }
    }

    @Override
    public int size() {
        return (int) entities.stream().filter(Entity::isActive).count();
    }
}
