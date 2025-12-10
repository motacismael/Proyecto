package com.sakila.model;

import com.sakila.core.Entity;
import javafx.beans.property.*;

/**
 * Entidad Film (tabla: film).
 */
public class Film extends Entity {

    private final StringProperty title;
    private final StringProperty description;
    private final IntegerProperty releaseYear;
    private final ObjectProperty<Language> language;
    private final StringProperty rating;
    private final IntegerProperty rentalDuration;
    private final DoubleProperty rentalRate;
    private final IntegerProperty length;
    private final DoubleProperty replacementCost;

    public Film(int filmId, String title, String description, int releaseYear,
            Language language, String rating) {
        super(filmId);
        this.title = new SimpleStringProperty(title);
        this.description = new SimpleStringProperty(description);
        this.releaseYear = new SimpleIntegerProperty(releaseYear);
        this.language = new SimpleObjectProperty<>(language);
        this.rating = new SimpleStringProperty(rating);
        this.rentalDuration = new SimpleIntegerProperty(3);
        this.rentalRate = new SimpleDoubleProperty(4.99);
        this.length = new SimpleIntegerProperty(120);
        this.replacementCost = new SimpleDoubleProperty(19.99);
    }

    public Film() {
        this(0, "", "", 2024, new Language(), "G");
    }

    @Override
    public String getTableName() {
        return "film";
    }

    public int getFilmId() {
        return getId();
    }

    public void setFilmId(int filmId) {
        setId(filmId);
    }

    public IntegerProperty filmIdProperty() {
        return new SimpleIntegerProperty(getId());
    }

    public String getTitle() {
        return title.get();
    }

    public void setTitle(String title) {
        this.title.set(title);
    }

    public StringProperty titleProperty() {
        return title;
    }

    public String getDescription() {
        return description.get();
    }

    public void setDescription(String description) {
        this.description.set(description);
    }

    public StringProperty descriptionProperty() {
        return description;
    }

    public int getReleaseYear() {
        return releaseYear.get();
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear.set(releaseYear);
    }

    public IntegerProperty releaseYearProperty() {
        return releaseYear;
    }

    public Language getLanguage() {
        return language.get();
    }

    public void setLanguage(Language language) {
        this.language.set(language);
    }

    public ObjectProperty<Language> languageProperty() {
        return language;
    }

    public int getLanguageId() {
        return language.get() != null ? language.get().getId() : 0;
    }

    public void setLanguageId(int languageId) {
        if (language.get() == null) {
            language.set(new Language(languageId, ""));
        } else {
            language.get().setId(languageId);
        }
    }

    public String getRating() {
        return rating.get();
    }

    public void setRating(String rating) {
        this.rating.set(rating);
    }

    public StringProperty ratingProperty() {
        return rating;
    }

    public int getRentalDuration() {
        return rentalDuration.get();
    }

    public void setRentalDuration(int rentalDuration) {
        this.rentalDuration.set(rentalDuration);
    }

    public IntegerProperty rentalDurationProperty() {
        return rentalDuration;
    }

    public double getRentalRate() {
        return rentalRate.get();
    }

    public void setRentalRate(double rentalRate) {
        this.rentalRate.set(rentalRate);
    }

    public DoubleProperty rentalRateProperty() {
        return rentalRate;
    }

    public int getLength() {
        return length.get();
    }

    public void setLength(int length) {
        this.length.set(length);
    }

    public IntegerProperty lengthProperty() {
        return length;
    }

    public double getReplacementCost() {
        return replacementCost.get();
    }

    public void setReplacementCost(double replacementCost) {
        this.replacementCost.set(replacementCost);
    }

    public DoubleProperty replacementCostProperty() {
        return replacementCost;
    }

    @Override
    public String toString() {
        return "Film{" +
                "filmId=" + getId() +
                ", title='" + title.get() + '\'' +
                ", releaseYear=" + releaseYear.get() +
                ", rating='" + rating.get() + '\'' +
                '}';
    }
}
