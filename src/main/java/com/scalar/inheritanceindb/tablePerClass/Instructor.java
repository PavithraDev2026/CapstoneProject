package com.scalar.inheritanceindb.tablePerClass;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Instructor extends User {
    private Float ratings;
    private  String currentBatch;
}
