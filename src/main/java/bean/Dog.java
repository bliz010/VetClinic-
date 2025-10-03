package bean;

public class Dog {
    private String dogName;
    private String breed;
    private int age;
    private String owner_email;

    // Default constructor
    public Dog() {}

    // Constructor with fields
    public Dog(String dogName, String breed, int age, String owner_email) {
        this.dogName = dogName;
        this.breed = breed;
        this.age = age;
        this.owner_email = owner_email;
    }

    // Getters and Setters
    public String getdogName() {
        return dogName;
    }

    public void setdogName(String dogName) {
        this.dogName = dogName;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getowner_email() {
        return owner_email;
    }

    public void setowner_email(String owner_email) {
        this.owner_email = owner_email;
    }
}