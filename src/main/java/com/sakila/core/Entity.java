package com.sakila.core;

import java.sql.Timestamp;

/**
 * Clase base para todas las entidades del sistema.
 */
public abstract class Entity {

    protected int id;
    protected boolean active; // Soft delete
    protected Timestamp lastUpdate;

    public Entity() {
        this.active = true;
        this.lastUpdate = new Timestamp(System.currentTimeMillis());
    }

    public Entity(int id) {
        this();
        this.id = id;
    }

    public abstract String getTableName();

    public String getIdColumnName() {
        return getTableName() + "_id";
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Timestamp getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(Timestamp lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public void updateTimestamp() {
        this.lastUpdate = new Timestamp(System.currentTimeMillis());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Entity entity = (Entity) obj;
        return id == entity.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "id=" + id +
                ", active=" + active +
                ", lastUpdate=" + lastUpdate +
                '}';
    }
}
