package model;

public class Payment {

    private String memberName;
    private String subscriptionType;
    private double amount;
    private String paymentDate;

    public Payment(String memberName, String subscriptionType, double amount, String paymentDate) {
        this.memberName = memberName;
        this.subscriptionType = subscriptionType;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getSubscriptionType() {
        return subscriptionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }
}