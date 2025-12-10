package com.sakila.controller;

import com.sakila.model.Film;
import com.sakila.model.Language;
import com.sakila.manager.FilmManager;
import com.sakila.manager.LanguageManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controlador para la gestión de películas.
 */
public class FilmController {

    @FXML
    private TableView<Film> filmTable;

    @FXML
    private TableColumn<Film, Integer> colId;

    @FXML
    private TableColumn<Film, String> colTitle;

    @FXML
    private TableColumn<Film, Integer> colYear;

    @FXML
    private TableColumn<Film, String> colRating;

    @FXML
    private TextField txtTitle;

    @FXML
    private TextArea txtDescription;

    @FXML
    private TextField txtYear;

    @FXML
    private ComboBox<String> cmbLanguage;

    @FXML
    private ComboBox<String> cmbRating;

    @FXML
    private Button btnNew;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnDelete;

    // ==================== Datos ====================
    private ObservableList<Film> filmList = FXCollections.observableArrayList();
    private Film selectedFilm;

    private FilmManager filmManager;
    private LanguageManager languageManager;

    @FXML
    public void initialize() {
        try {
            filmManager = new FilmManager();
            languageManager = filmManager.getLanguageManager();
        } catch (Exception e) {
            showError("Error de Conexión",
                    "No se pudo conectar a la base de datos.\n" +
                            "Verifica que MySQL esté corriendo y la BD Sakila esté configurada.\n" +
                            "Error: " + e.getMessage());
            return;
        }

        configureTableColumns();
        configureComboBoxes();
        loadDataFromDatabase();
        configureTableSelection();
    }

    private void configureTableColumns() {
        colId.setCellValueFactory(new PropertyValueFactory<>("filmId"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("releaseYear"));
        colRating.setCellValueFactory(new PropertyValueFactory<>("rating"));

        filmTable.setItems(filmList);
    }

    private void configureComboBoxes() {
        try {

            ObservableList<String> languages = FXCollections.observableArrayList();
            for (Language lang : languageManager.get()) {
                languages.add(lang.getName());
            }
            cmbLanguage.setItems(languages);
            if (!languages.isEmpty()) {
                cmbLanguage.setValue(languages.get(0));
            }
        } catch (Exception e) {

            cmbLanguage.setItems(FXCollections.observableArrayList(
                    "English", "Italian", "Japanese", "Mandarin", "French", "German"));
            cmbLanguage.setValue("English");
        }

        cmbRating.setItems(FXCollections.observableArrayList(
                "G", "PG", "PG-13", "R", "NC-17"));
        cmbRating.setValue("G");
    }

    private void loadDataFromDatabase() {
        try {
            filmList.clear();
            filmList.addAll(filmManager.get());
            System.out.println("✅ Se cargaron " + filmList.size() + " películas desde la BD");
        } catch (Exception e) {
            showError("Error al Cargar Datos",
                    "No se pudieron cargar las películas desde la base de datos.\n" +
                            "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void configureTableSelection() {
        filmTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        selectedFilm = newValue;
                        loadFilmToForm(newValue);
                    }
                });
    }

    private void loadFilmToForm(Film film) {
        txtTitle.setText(film.getTitle());
        txtDescription.setText(film.getDescription());
        txtYear.setText(String.valueOf(film.getReleaseYear()));
        cmbRating.setValue(film.getRating());
    }

    private void clearForm() {
        txtTitle.clear();
        txtDescription.clear();
        txtYear.clear();
        if (!cmbLanguage.getItems().isEmpty()) {
            cmbLanguage.setValue(cmbLanguage.getItems().get(0));
        }
        cmbRating.setValue("G");
        filmTable.getSelectionModel().clearSelection();
        selectedFilm = null;
    }

    @FXML
    private void handleNew() {
        clearForm();
        showInfo("Nuevo Registro", "Complete el formulario para crear una nueva película.");
    }

    @FXML
    private void handleSave() {
        if (validateForm()) {
            try {

                Film newFilm = new Film();
                newFilm.setTitle(txtTitle.getText());
                newFilm.setDescription(txtDescription.getText());
                newFilm.setReleaseYear(Integer.parseInt(txtYear.getText()));

                String selectedLanguageName = cmbLanguage.getValue();
                Language language = languageManager.getByName(selectedLanguageName);
                if (language == null) {

                    language = languageManager.get(1);
                }
                newFilm.setLanguage(language);
                newFilm.setRating(cmbRating.getValue());

                int newId = filmManager.post(newFilm);

                if (newId > 0) {

                    filmList.add(newFilm);
                    clearForm();
                    showSuccess("Guardado", "La película se ha guardado correctamente con ID: " + newId);
                } else {
                    showError("Error", "No se pudo guardar la película en la base de datos.");
                }
            } catch (Exception e) {
                showError("Error al Guardar", "Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleUpdate() {
        if (selectedFilm == null) {
            showWarning("Advertencia", "Seleccione una película para actualizar.");
            return;
        }

        if (validateForm()) {
            try {

                selectedFilm.setTitle(txtTitle.getText());
                selectedFilm.setDescription(txtDescription.getText());
                selectedFilm.setReleaseYear(Integer.parseInt(txtYear.getText()));

                String selectedLanguageName = cmbLanguage.getValue();
                Language language = languageManager.getByName(selectedLanguageName);
                if (language == null) {
                    language = languageManager.get(1);
                }
                selectedFilm.setLanguage(language);
                selectedFilm.setRating(cmbRating.getValue());

                boolean success = filmManager.put(selectedFilm);

                if (success) {

                    filmTable.refresh();
                    showSuccess("Actualizado", "La película se ha actualizado correctamente.");
                } else {
                    showError("Error", "No se pudo actualizar la película en la base de datos.");
                }
            } catch (Exception e) {
                showError("Error al Actualizar", "Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleDelete() {
        if (selectedFilm == null) {
            showWarning("Advertencia", "Seleccione una película para eliminar.");
            return;
        }

        Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
        confirmDialog.setTitle("Confirmar Eliminación");
        confirmDialog.setHeaderText("¿Está seguro de marcar esta película como inactiva?");
        confirmDialog.setContentText("Película: " + selectedFilm.getTitle());

        confirmDialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {

                    boolean success = filmManager.delete(selectedFilm.getFilmId());

                    if (success) {

                        filmList.remove(selectedFilm);
                        clearForm();
                        showSuccess("Eliminado", "La película se ha marcado como inactiva.");
                    } else {
                        showError("Error", "No se pudo eliminar la película de la base de datos.");
                    }
                } catch (Exception e) {
                    showError("Error al Eliminar", "Error: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }

    private boolean validateForm() {
        String errors = "";

        if (txtTitle.getText().trim().isEmpty()) {
            errors += "- El título es obligatorio.\n";
        }

        if (txtYear.getText().trim().isEmpty()) {
            errors += "- El año de lanzamiento es obligatorio.\n";
        } else {
            try {
                int year = Integer.parseInt(txtYear.getText());
                if (year < 1888 || year > 2100) {
                    errors += "- El año debe estar entre 1888 y 2100.\n";
                }
            } catch (NumberFormatException e) {
                errors += "- El año debe ser un número válido.\n";
            }
        }

        if (!errors.isEmpty()) {
            showError("Errores de Validación", errors);
            return false;
        }

        return true;
    }

    private void showInfo(String title, String message) {
        showAlert(Alert.AlertType.INFORMATION, title, message);
    }

    private void showSuccess(String title, String message) {
        showAlert(Alert.AlertType.INFORMATION, title, message);
    }

    private void showWarning(String title, String message) {
        showAlert(Alert.AlertType.WARNING, title, message);
    }

    private void showError(String title, String message) {
        showAlert(Alert.AlertType.ERROR, title, message);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
