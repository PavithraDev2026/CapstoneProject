package com.scalar.inheritanceindb.joinedTable;

import jakarta.persistence.Entity;

@Entity(name="jt_instructor")
public class Instructor extends User{
    private Float ratings;
    private  String currentBatch;
}
