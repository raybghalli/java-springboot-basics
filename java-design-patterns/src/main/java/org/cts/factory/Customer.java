package org.cts.factory;

public class Customer implements User{

    private String name;

    private String role;

    public Customer(String name, String role) {
        this.name = name;
        this.role = role;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
