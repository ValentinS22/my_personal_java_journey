package com.tarkev.learner;

public final class Learner {
    private final int ID;
    private final String name;
    private final String email;

    public Learner(int ID, String name, String email) {
        if(ID <= 0) {
            throw new IllegalArgumentException("ID needs to be greater then 0.");
        }
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }
        if(email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }
        if(!email.contains("@")) {
            throw new IllegalArgumentException("Email does not contain an @ sign.");
        }
        if(email.strip().contains(" ")) {
            throw new IllegalArgumentException("Email is not allowed to contain whitespaces.");
        }

        this.ID = ID;
        this.name = name;
        this.email = email.strip().toLowerCase();
    }

    @Override
    public boolean equals(Object other) {
        if(this == other) {
            return true;
        }

        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        Learner otherLearner = (Learner) other;

        return this.ID == otherLearner.ID;
    }

    @Override
    public String toString() {
        String formatted = ("ID: %d, Name: %s").formatted(this.ID, this.name);
        return formatted;
    }
}
