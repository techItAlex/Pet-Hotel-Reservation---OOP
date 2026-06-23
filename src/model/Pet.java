package model;

public class Pet {
    private int petId;
    private int ownerId;
    private String petName;
    private String petType;
    private String breed;
    private int age;
    private String specialNotes;

    public Pet() {
    }

    public Pet(int petId, int ownerId, String petName, String petType, String breed, int age, String specialNotes) {
        this.petId = petId;
        this.ownerId = ownerId;
        this.petName = petName;
        this.petType = petType;
        this.breed = breed;
        this.age = age;
        this.specialNotes = specialNotes;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public String getPetType() {
        return petType;
    }

    public void setPetType(String petType) {
        this.petType = petType;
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

    public String getSpecialNotes() {
        return specialNotes;
    }

    public void setSpecialNotes(String specialNotes) {
        this.specialNotes = specialNotes;
    }
}

