package com.learn.day10.io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SerializationDemo {

    public static void main(String[] args) {
        String filename = "user.ser";
        User user = new User("testuser", 15, "pa$$w0rd");

        // --- Serialize the object ---
        System.out.println("--- Serializing User Object ---");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(user);
            System.out.println("User object serialized to " + filename);
            System.out.println("Original object: " + user);
        } catch (IOException e) {
            System.err.println("Error during serialization: " + e.getMessage());
        }

        // --- Deserialize the object ---
        System.out.println("\n--- Deserializing User Object ---");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            User deserializedUser = (User) ois.readObject();
            System.out.println("User object deserialized from " + filename);
            System.out.println("Deserialized object: " + deserializedUser);
            System.out.println("Note that the 'password' field is null because it was marked as transient.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error during deserialization: " + e.getMessage());
        }
    }
}

class User implements Serializable {
    // A version ID for the class to ensure compatibility during deserialization
    private static final long serialVersionUID = 1L;

    private String username;
    private int level;
    private transient String password; // This field will NOT be serialized

    public User(String username, int level, String password) {
        this.username = username;
        this.level = level;
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{username='" + username + "', level=" + level + ", password='" + password + "'}";
    }
}
