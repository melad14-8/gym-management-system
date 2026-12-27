package controller;

import data.FileManager;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.GymClass;
import model.Member;
import model.Payment;
import model.Session;
import model.Trainer;

public class DashboardController {

    @FXML
    private Label lblUsername;

    @FXML
    private Label lblTotalMembers;

    @FXML
    private Label lblTotalTrainers;

    @FXML
    private Label lblTotalClasses;

    @FXML
    private Label lblTotalPayments;

    @FXML
    public void initialize() {

        if (Session.currentUser != null && !Session.currentUser.isEmpty()) {
            lblUsername.setText(Session.currentUser);
        } else {
            lblUsername.setText("Admin");
        }

        List<Member> members = FileManager.loadMembers();
        List<Trainer> trainers = FileManager.loadTrainers();
        List<GymClass> classes = FileManager.loadGymClasses();
        List<Payment> payments = FileManager.loadPayments();

        lblTotalMembers.setText(String.valueOf(members.size()));
        lblTotalTrainers.setText(String.valueOf(trainers.size()));
        lblTotalClasses.setText(String.valueOf(classes.size()));

        double totalPayments = 0;

        for (Payment payment : payments) {
            totalPayments += payment.getAmount();
        }

        lblTotalPayments.setText(totalPayments + " NIS");
    }

    @FXML
    private void openMembers(ActionEvent event) {
        openPage(event, "/view/Members.fxml");
    }

    @FXML
    private void openTrainers(ActionEvent event) {
        openPage(event, "/view/Trainers.fxml");
    }

    @FXML
    private void openClasses(ActionEvent event) {
        openPage(event, "/view/GymClasses.fxml");
    }

    @FXML
    private void openPayments(ActionEvent event) {
        openPage(event, "/view/Payments.fxml");
    }

    @FXML
    private void logout(ActionEvent event) {
        openPage(event, "/view/Login.fxml");
    }

    private void openPage(ActionEvent event, String page) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(page));

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}