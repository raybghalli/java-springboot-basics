package org.cts.factory;

public class Admin implements User{

    private String name;

    private String role;

    public Admin(String name, String role) {
        this.name = name;
        this.role = role;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "name='" + name + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
