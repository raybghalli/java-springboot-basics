package org.cts.factory;

public class UserFactory {

    public static User createUser(String name, String role) {

        return switch (role.toLowerCase()) {
            case "customer" -> new Customer(name, role);
            case "admin" -> new Admin(name, role);
            default -> null;
        };
    }
}
