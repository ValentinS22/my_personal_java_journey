package com.tarkev.course;

import java.util.Objects;

final class CourseCode {

    private final String value;

    public CourseCode(String value) {
        if(value == null) {
            throw new IllegalArgumentException("Code is required.");
        }
        if(value.isBlank()) {
            throw new IllegalArgumentException("Code is neither allowed to be empty or blank.");
        }
        if(value.strip().startsWith("-") || value.strip().endsWith("-")) {
            throw new IllegalArgumentException("Code should neither start nor end with a hyphen.");
        }

        this.value = value.strip().toUpperCase();
    }

    @Override
    public boolean equals(Object other) {
        if(this == other) {
            return true;
        }

        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        CourseCode code = (CourseCode) other;

        return value.equals(code.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }

}
