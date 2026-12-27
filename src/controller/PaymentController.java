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
import model.Payment;

public class PaymentController {

    @FXML private TextField txtMemberName;
    @FXML private ComboBox<String> comboSubscription;
    @FXML private TextField txtAmount;
    @FXML private TextField txtPaymentDate;

    @FXML private TableView<Payment> tablePayments;
    @FXML private TableColumn<Payment, String> colMemberName;
    @FXML private TableColumn<Payment, String> colSubscription;
    @FXML private TableColumn<Payment, Double> colAmount;
    @FXML private TableColumn<Payment, String> colPaymentDate;

    private ObservableList<Payment> paymentsList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        comboSubscription.getItems().addAll(
                "Monthly",
                "3 Months",
                "6 Months",
                "Yearly"
        );

        colMemberName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getMemberName()));

        colSubscription.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getSubscriptionType()));

        colAmount.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getAmount()));

        colPaymentDate.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getPaymentDate()));

        loadPayments();

        tablePayments.setItems(paymentsList);

        tablePayments.setOnMouseClicked(event -> {
            Payment selected = tablePayments.getSelectionModel().getSelectedItem();

            if (selected != null) {
                txtMemberName.setText(selected.getMemberName());
                comboSubscription.setValue(selected.getSubscriptionType());
                txtAmount.setText(String.valueOf(selected.getAmount()));
                txtPaymentDate.setText(selected.getPaymentDate());
            }
        });
    }

    private void loadPayments() {
        try {
            List<Payment> payments = FileManager.loadPayments();
            paymentsList.clear();
            paymentsList.addAll(payments);
        } catch (Exception e) {
            paymentsList.clear();
        }
    }

    @FXML
    public void addPayment() {

        String memberName = txtMemberName.getText().trim();
        String subscription = comboSubscription.getValue();
        String amountText = txtAmount.getText().trim();
        String paymentDate = txtPaymentDate.getText().trim();

        if (memberName.isEmpty() || subscription == null || amountText.isEmpty() || paymentDate.isEmpty()) {
            showAlert("Please fill all fields");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);

            if (amount <= 0) {
                showAlert("Amount must be greater than 0");
                return;
            }

            Payment payment = new Payment(memberName, subscription, amount, paymentDate);

            paymentsList.add(payment);
            FileManager.savePayment(payment);

            clearFields();

            showInfo("Payment added successfully");

        } catch (NumberFormatException e) {
            showAlert("Amount must be a number");
        }
    }

    @FXML
    public void deletePayment() {

        Payment selected = tablePayments.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select payment first");
            return;
        }

        paymentsList.remove(selected);
        FileManager.saveAllPayments(paymentsList);

        clearFields();

        showInfo("Payment deleted successfully");
    }

    @FXML
    public void clearFields() {
        txtMemberName.clear();
        comboSubscription.setValue(null);
        txtAmount.clear();
        txtPaymentDate.clear();
    }

    @FXML
    public void goBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/Dashboard.fxml"));
            Stage stage = (Stage) txtMemberName.getScene().getWindow();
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