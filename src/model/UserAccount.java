package model;

public class UserAccount {

    private String name;
    private String username;
    private String password;
    private String phone;
    private int age;

    public UserAccount(String name, String username, String password, String phone, int age) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }
}