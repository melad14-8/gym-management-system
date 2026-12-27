package model;

public class Member extends User {

    private String phone;
    private int age;

    public Member(String name, String phone, int age) {
        super(name, "", "");
        this.phone = phone;
        this.age = age;
    }

    @Override
    public String getRole() {
        return "Member";
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }
}