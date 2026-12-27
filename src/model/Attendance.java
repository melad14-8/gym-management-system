package model;

public class Attendance {

    private String memberName;
    private String date;
    private String status;

    public Attendance(String memberName, String date, String status) {
        this.memberName = memberName;
        this.date = date;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}