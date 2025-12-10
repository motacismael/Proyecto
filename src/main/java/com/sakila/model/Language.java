package com.sakila.model;

import com.sakila.core.Entity;
import javafx.beans.property.*;

/**
 * Entidad Language (tabla: language).
 */
public class Language extends Entity {

    private final StringProperty name;

    public Language(int languageId, String name) {
        super(languageId);
        this.name = new SimpleStringProperty(name);
    }

    public Language() {
        this(0, "");
    }

    @Override
    public String getTableName() {
        return "language";
    }

    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return name;
    }

    @Override
    public String toString() {
        return name.get();
    }
}
