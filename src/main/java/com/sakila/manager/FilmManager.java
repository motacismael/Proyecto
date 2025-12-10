package com.sakila.manager;

import com.sakila.model.Film;
import com.sakila.model.Language;

import java.sql.*;
import java.util.List;

/**
 * Gestor de películas.
 */
public class FilmManager extends BaseManager<Film> {

    private LanguageManager languageManager;

    public FilmManager() {
        super();
        this.languageManager = new LanguageManager();

        try {
            reload();
        } catch (Exception e) {
            System.err.println("❌ Error al cargar Films: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    protected String getEntityName() {
        return "Film";
    }

    @Override
    protected String getTableName() {
        return "film";
    }

    @Override
    protected Film mapResultSetToEntity(ResultSet rs) throws SQLException {
        int filmId = rs.getInt("film_id");
        String title = rs.getString("title");
        String description = rs.getString("description");
        Integer releaseYear = rs.getInt("release_year");
        int languageId = rs.getInt("language_id");
        String rating = rs.getString("rating");

        Language language = languageManager.get(languageId);
        if (language == null) {
            language = new Language(languageId, "Unknown");
        }

        Film film = new Film(filmId, title, description, releaseYear, language, rating);

        int rentalDuration = rs.getInt("rental_duration");
        double rentalRate = rs.getDouble("rental_rate");
        Integer length = rs.getInt("length");
        double replacementCost = rs.getDouble("replacement_cost");

        film.setRentalDuration(rentalDuration);
        film.setRentalRate(rentalRate);
        film.setLength(length);
        film.setReplacementCost(replacementCost);
        film.setActive(true);

        return film;
    }

    @Override
    public int post(Film entity) throws SQLException {
        String sql = "INSERT INTO film (title, description, release_year, language_id, " +
                "rental_duration, rental_rate, length, replacement_cost, rating, last_update) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, entity.getTitle());
            pstmt.setString(2, entity.getDescription());
            pstmt.setInt(3, entity.getReleaseYear());
            pstmt.setInt(4, entity.getLanguageId());
            pstmt.setInt(5, entity.getRentalDuration());
            pstmt.setDouble(6, entity.getRentalRate());
            pstmt.setInt(7, entity.getLength());
            pstmt.setDouble(8, entity.getReplacementCost());
            pstmt.setString(9, entity.getRating());

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        entity.setFilmId(generatedId);

                        entities.add(entity);
                        System.out.println("✅ Film creado: " + entity.getTitle());
                        return generatedId;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al crear Film: " + e.getMessage());
            throw e;
        }
        return 0;
    }

    @Override
    public boolean put(Film entity) throws SQLException {
        String sql = "UPDATE film SET title = ?, description = ?, release_year = ?, " +
                "language_id = ?, rental_duration = ?, rental_rate = ?, length = ?, " +
                "replacement_cost = ?, rating = ?, last_update = NOW() " +
                "WHERE film_id = ?";

        try (Connection conn = dbManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, entity.getTitle());
            pstmt.setString(2, entity.getDescription());
            pstmt.setInt(3, entity.getReleaseYear());
            pstmt.setInt(4, entity.getLanguageId());
            pstmt.setInt(5, entity.getRentalDuration());
            pstmt.setDouble(6, entity.getRentalRate());
            pstmt.setInt(7, entity.getLength());
            pstmt.setDouble(8, entity.getReplacementCost());
            pstmt.setString(9, entity.getRating());
            pstmt.setInt(10, entity.getFilmId());

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Film actualizado: " + entity.getTitle());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar Film: " + e.getMessage());
            throw e;
        }

        return false;
    }

    public List<Film> searchByTitle(String title) throws SQLException {
        return entities.stream()
                .filter(f -> f.getTitle().toLowerCase().contains(title.toLowerCase()) && f.isActive())
                .toList();
    }

    public LanguageManager getLanguageManager() {
        return languageManager;
    }
}
