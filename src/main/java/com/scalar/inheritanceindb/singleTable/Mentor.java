package com.scalar.inheritanceindb.singleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name="st_mentor")
@DiscriminatorValue("mentor")
public class Mentor extends User{
    private String company;
    private Integer experience;
}
