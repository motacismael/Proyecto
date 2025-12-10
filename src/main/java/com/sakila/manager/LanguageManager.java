package com.sakila.manager;

import com.sakila.model.Language;

import java.sql.*;

/**
 * Gestor de idiomas.
 */
public class LanguageManager extends BaseManager<Language> {

    public LanguageManager() {
        super();

        try {
            reload();
        } catch (Exception e) {
            System.err.println("❌ Error al cargar Languages: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    protected String getEntityName() {
        return "Language";
    }

    @Override
    protected String getTableName() {
        return "language";
    }

    @Override
    protected Language mapResultSetToEntity(ResultSet rs) throws SQLException {
        int languageId = rs.getInt("language_id");
        String name = rs.getString("name");

        Language language = new Language(languageId, name);
        language.setActive(true);

        return language;
    }

    @Override
    public int post(Language entity) throws SQLException {
        String sql = "INSERT INTO language (name, last_update) VALUES (?, NOW())";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, entity.getName());

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        entity.setId(generatedId);

                        entities.add(entity);
                        System.out.println("✅ Language creado: " + entity.getName());
                        return generatedId;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al crear Language: " + e.getMessage());
            throw e;
        }

        return 0;
    }

    @Override
    public boolean put(Language entity) throws SQLException {
        String sql = "UPDATE language SET name = ?, last_update = NOW() WHERE language_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, entity.getName());
            pstmt.setInt(2, entity.getId());

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Language actualizado: " + entity.getName());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar Language: " + e.getMessage());
            throw e;
        }

        return false;
    }

    public Language getByName(String name) throws SQLException {
        for (Language lang : entities) {
            if (lang.getName().equalsIgnoreCase(name) && lang.isActive()) {
                return lang;
            }
        }
        return null;
    }
}
