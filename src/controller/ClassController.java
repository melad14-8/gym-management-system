package controller;

import data.FileManager;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.GymClass;

public class ClassController {

    @FXML
    private TextField txtClassName;

    @FXML
    private TextField txtTrainerName;

    @FXML
    private TextField txtTime;

    @FXML
    private TextField txtCapacity;

    @FXML
    private TableView<GymClass> tableClasses;

    @FXML
    private TableColumn<GymClass, String> colClassName;

    @FXML
    private TableColumn<GymClass, String> colTrainerName;

    @FXML
    private TableColumn<GymClass, String> colTime;

    @FXML
    private TableColumn<GymClass, Integer> colCapacity;

    private ObservableList<GymClass> classesList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colClassName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getClassName()));

        colTrainerName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getTrainerName()));

        colTime.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getTime()));

        colCapacity.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getCapacity()));

        loadClasses();

        tableClasses.setItems(classesList);

        tableClasses.setOnMouseClicked(event -> {
            GymClass selected = tableClasses.getSelectionModel().getSelectedItem();

            if (selected != null) {
                txtClassName.setText(selected.getClassName());
                txtTrainerName.setText(selected.getTrainerName());
                txtTime.setText(selected.getTime());
                txtCapacity.setText(String.valueOf(selected.getCapacity()));
            }
        });
    }

    private void loadClasses() {
        try {
            List<GymClass> classes = FileManager.loadGymClasses();
            classesList.clear();
            classesList.addAll(classes);
        } catch (Exception e) {
            classesList.clear();
        }
    }

    @FXML
    public void addClass() {

        String className = txtClassName.getText().trim();
        String trainerName = txtTrainerName.getText().trim();
        String time = txtTime.getText().trim();
        String capacityText = txtCapacity.getText().trim();

        if (className.isEmpty() || trainerName.isEmpty() || time.isEmpty() || capacityText.isEmpty()) {
            showAlert("Please fill all fields");
            return;
        }

        try {
            int capacity = Integer.parseInt(capacityText);

            if (capacity <= 0) {
                showAlert("Capacity must be greater than 0");
                return;
            }

            GymClass gymClass = new GymClass(className, trainerName, time, capacity);

            classesList.add(gymClass);
            FileManager.saveGymClass(gymClass);

            clearFields();

            showInfo("Class added successfully");

        } catch (NumberFormatException e) {
            showAlert("Capacity must be a number");
        }
    }

    @FXML
    public void deleteClass() {

        GymClass selected = tableClasses.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select class first");
            return;
        }

        classesList.remove(selected);
        FileManager.saveAllGymClasses(classesList);

        clearFields();

        showInfo("Class deleted successfully");
    }

    @FXML
    public void clearFields() {
        txtClassName.clear();
        txtTrainerName.clear();
        txtTime.clear();
        txtCapacity.clear();
    }

    @FXML
    public void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
            Stage stage = (Stage) txtClassName.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}