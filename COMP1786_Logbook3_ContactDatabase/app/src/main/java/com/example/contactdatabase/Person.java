package com.example.contactdatabase;

public class Person {

    private String name;
    private String birthDate;
    private String email;
    private int id;
    private int avatarResourceId;

    public Person(String name, String birthDate, String email, int avatarResourceId) {
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.avatarResourceId = avatarResourceId;
    }

    public Person(int id, String name, String birthDate, String email, int avatarResourceId) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.avatarResourceId = avatarResourceId;
    }

    // Các hàm Getters và Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAvatarResourceId() { return avatarResourceId; }
}