package org.cts.factory;

public class UserManagementApp {

    public static void main(String[] args) {

        User u1 = UserFactory.createUser("user1", "Customer");
        User u2 = UserFactory.createUser("user2", "admin");

        System.out.println(u1);
        System.out.println(u2);
    }
}
