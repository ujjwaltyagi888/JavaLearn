package com.learn.day01.solutions;

// 2. Class is final
public final class Credentials {
    // 1. Fields are private and final
    private final String username;
    private final String password;

    // 3. Constructor to initialize fields
    public Credentials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // 4. Getter methods
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // 4. No setter methods
}

class Exercise2_Solution {
    public static void main(String[] args) {
        // 5. Create an instance
        Credentials creds = new Credentials("admin", "s3cr3t");

        System.out.println("Username: " + creds.getUsername());

        // The following lines would cause a compilation error, proving immutability:
        // creds.username = "guest"; // Error: username is final
        // creds.setUsername("guest"); // Error: setUsername method does not exist
    }
