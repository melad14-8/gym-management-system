package controller;

import data.FileManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.Session;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMessage;

    @FXML
    public void handleLogin() {

        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setStyle("-fx-text-fill: red;");
            lblMessage.setText("Enter Username and Password");
            return;
        }

        if ((username.equals("admin") && password.equals("123"))
                || FileManager.checkUserLogin(username, password)) {

            Session.currentUser = username;

            try {
                Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));

                Stage stage = (Stage) txtUsername.getScene().getWindow();

                stage.setScene(new Scene(root));
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            lblMessage.setStyle("-fx-text-fill: red;");
            lblMessage.setText("Wrong Username or Password");
        }
    }

    @FXML
    public void openRegister() {

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Register.fxml"));

            Stage stage = (Stage) txtUsername.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void forgotPassword() {

        String username = txtUsername.getText();

        if (username.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Password Recovery");
            alert.setHeaderText(null);
            alert.setContentText("Enter Username First");
            alert.showAndWait();
            return;
        }

        if (username.equals("admin")) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Password Recovery");
            alert.setHeaderText(null);
            alert.setContentText("Admin Password Is: 123");
            alert.showAndWait();
            return;
        }

        String password = FileManager.getPasswordByUsername(username);

        if (password != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Password Recovery");
            alert.setHeaderText(null);
            alert.setContentText("Your Password Is: " + password);
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Password Recovery");
            alert.setHeaderText(null);
            alert.setContentText("Username Not Found");
            alert.showAndWait();
        }
    }
}