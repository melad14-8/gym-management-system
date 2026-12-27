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
import model.Member;

public class MemberController {

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtAge;

    @FXML
    private TableView<Member> tableMembers;

    @FXML
    private TableColumn<Member, String> colName;

    @FXML
    private TableColumn<Member, String> colPhone;

    @FXML
    private TableColumn<Member, Integer> colAge;

    private ObservableList<Member> membersList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        colPhone.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getPhone()));

        colAge.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getAge()));

        loadMembers();

        tableMembers.setItems(membersList);

        tableMembers.setOnMouseClicked(event -> {
            Member selected = tableMembers.getSelectionModel().getSelectedItem();

            if (selected != null) {
                txtName.setText(selected.getName());
                txtPhone.setText(selected.getPhone());
                txtAge.setText(String.valueOf(selected.getAge()));
            }
        });
    }

    private void loadMembers() {
        try {
            List<Member> members = FileManager.loadMembers();
            membersList.clear();
            membersList.addAll(members);
        } catch (Exception e) {
            membersList.clear();
        }
    }

    @FXML
    public void addMember() {

        String name = txtName.getText().trim();
        String phone = txtPhone.getText().trim();
        String ageText = txtAge.getText().trim();

        if (name.isEmpty() || phone.isEmpty() || ageText.isEmpty()) {
            showAlert("Please fill all fields");
            return;
        }

        try {
            int age = Integer.parseInt(ageText);

            if (age <= 0 || age > 100) {
                showAlert("Age must be between 1 and 100");
                return;
            }

            Member member = new Member(name, phone, age);

            membersList.add(member);
            FileManager.saveMember(member);

            clearFields();

            showInfo("Member added successfully");

        } catch (NumberFormatException e) {
            showAlert("Age must be a number");
        }
    }

    @FXML
    public void deleteMember() {

        Member selectedMember = tableMembers.getSelectionModel().getSelectedItem();

        if (selectedMember == null) {
            showAlert("Select member first");
            return;
        }

        membersList.remove(selectedMember);

        FileManager.saveAllMembers(membersList);

        clearFields();

        showInfo("Member deleted successfully");
    }

    @FXML
    public void clearFields() {
        txtName.clear();
        txtPhone.clear();
        txtAge.clear();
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