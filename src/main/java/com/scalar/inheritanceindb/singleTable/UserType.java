package com.scalar.inheritanceindb.singleTable;

public enum UserType {
    TAS("tas"),MENTOR("mentor"),INSTRUCTOR("instructor");
    private String description;

    // Constructor
    UserType(String description) {
        this.description = description;
    }

    // Getter method
    public String getDescription() {
        return description;
    }

}
