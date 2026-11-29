package app;

import model.User;

public class Main {
    public static void main(String[] args) {
        User user = new User("Zhivka");
        System.out.println("User: " + user.getName());
    }
}

