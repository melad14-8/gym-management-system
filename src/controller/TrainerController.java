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
import model.Trainer;

public class TrainerController {

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtSpecialization;

    @FXML
    private TextField txtPhone;

    @FXML
    private TableView<Trainer> tableTrainers;

    @FXML
    private TableColumn<Trainer, String> colName;

    @FXML
    private TableColumn<Trainer, String> colSpecialization;

    @FXML
    private TableColumn<Trainer, String> colPhone;

    private ObservableList<Trainer> trainersList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        colSpecialization.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getSpecialization()));

        colPhone.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getPhone()));

        loadTrainers();

        tableTrainers.setItems(trainersList);

        tableTrainers.setOnMouseClicked(event -> {

            Trainer selected = tableTrainers.getSelectionModel().getSelectedItem();

            if (selected != null) {
                txtName.setText(selected.getName());
                txtSpecialization.setText(selected.getSpecialization());
                txtPhone.setText(selected.getPhone());
            }
        });
    }

    private void loadTrainers() {
        try {
            List<Trainer> trainers = FileManager.loadTrainers();
            trainersList.clear();
            trainersList.addAll(trainers);
        } catch (Exception e) {
            trainersList.clear();
        }
    }

    @FXML
    public void addTrainer() {

        String name = txtName.getText().trim();
        String specialization = txtSpecialization.getText().trim();
        String phone = txtPhone.getText().trim();

        if (name.isEmpty() || specialization.isEmpty() || phone.isEmpty()) {
            showAlert("Please fill all fields");
            return;
        }

        Trainer trainer = new Trainer(name, specialization, phone);

        trainersList.add(trainer);

        FileManager.saveTrainer(trainer);

        clearFields();

        showInfo("Trainer added successfully");
    }

    @FXML
    public void deleteTrainer() {

        Trainer selectedTrainer = tableTrainers.getSelectionModel().getSelectedItem();

        if (selectedTrainer == null) {
            showAlert("Select trainer first");
            return;
        }

        trainersList.remove(selectedTrainer);

        FileManager.saveAllTrainers(trainersList);

        clearFields();

        showInfo("Trainer deleted successfully");
    }

    @FXML
    public void clearFields() {
        txtName.clear();
        txtSpecialization.clear();
        txtPhone.clear();
    }

    @FXML
    public void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
            Stage stage = (Stage) txtName.getScene().getWindow();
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