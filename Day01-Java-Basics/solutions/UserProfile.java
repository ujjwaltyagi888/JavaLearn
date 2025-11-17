package com.learn.day01.solutions;

import java.util.ArrayList;
import java.util.List;

// 2. Make the class final
public final class UserProfile {
    // 2. Make fields private and final
    private final String name;
    private final List<String> hobbies;

    // 3. Perform a defensive copy in the constructor
    public UserProfile(String name, List<String> hobbies) {
        this.name = name;
        // Create a new list containing the same elements
        this.hobbies = new ArrayList<>(hobbies);
    }

    public String getName() {
        return name;
    }

    // 4. Return a defensive copy from the getter
    public List<String> getHobbies() {
        // Return a copy, not the original internal list
        return new ArrayList<>(hobbies);
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "name='" + name + '\'' +
                ", hobbies=" + hobbies +
                '}';
    }
}

class Exercise3_Solution {
    public static void main(String[] args) {
        // 5. Create an original list of hobbies
        List<String> originalHobbies = new ArrayList<>();
        originalHobbies.add("Reading");
        originalHobbies.add("Hiking");

        // Create the UserProfile
        UserProfile profile = new UserProfile("Alice", originalHobbies);
        System.out.println("Original profile: " + profile);

        // Modify the original list
        originalHobbies.add("Swimming");
        System.out.println("Original hobbies list modified.");
        System.out.println("Profile after modifying original list: " + profile);
        System.out.println("--> Note: The profile's hobbies are unchanged.\n");

        // Get the list from the profile and try to modify it
        List<String> hobbiesFromProfile = profile.getHobbies();
        hobbiesFromProfile.add("Biking");
        System.out.println("Tried to add 'Biking' to the list returned by getHobbies().");
        System.out.println("Profile after trying to modify returned list: " + profile);
        System.out.println("--> Note: The profile's internal state is still protected.");
    }
