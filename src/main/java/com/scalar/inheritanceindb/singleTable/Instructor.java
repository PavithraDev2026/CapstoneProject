package com.scalar.inheritanceindb.singleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name="st_instructor")
@DiscriminatorValue("instructor")
public class Instructor extends User{
    private Float ratings;
    private  String currentBatch;
}
