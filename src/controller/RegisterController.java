package controller;

import data.FileManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.UserAccount;

public class RegisterController {

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtAge;

    @FXML
    private Label lblMessage;

    @FXML
    public void createAccount() {

        try {
            String name = txtName.getText();
            String username = txtUsername.getText();
            String password = txtPassword.getText();
            String phone = txtPhone.getText();
            int age = Integer.parseInt(txtAge.getText());

            if (name.isEmpty() || username.isEmpty() || password.isEmpty() || phone.isEmpty()) {
                lblMessage.setText("Please fill all fields");
                return;
            }

            UserAccount account = new UserAccount(name, username, password, phone, age);

            FileManager.saveUser(account);

            lblMessage.setStyle("-fx-text-fill: green;");
            lblMessage.setText("Account Created Successfully");

        } catch (Exception e) {
            lblMessage.setStyle("-fx-text-fill: red;");
            lblMessage.setText("Invalid Input");
        }
    }

    @FXML
    public void backToLogin() {

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));

            Stage stage = (Stage) txtName.getScene().getWindow();

            stage.setScene(new Scene(root));

            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}