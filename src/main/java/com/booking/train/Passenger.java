package com.booking.train;

public class Passenger {
    private final String name;
    private final int age;
    private final String gender;

    public Passenger(String name, int age, String gender) {
        this.name = requireText(name, "Passenger name");
        if (age < 1 || age > 120) {
            throw new IllegalArgumentException("Passenger age must be between 1 and 120.");
        }
        this.age = age;
        this.gender = requireText(gender, "Gender");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return name + " | Age: " + age + " | Gender: " + gender;
    }
}
