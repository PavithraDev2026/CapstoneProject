package com.scalar.inheritanceindb.tablePerClass;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Mentor extends User{
    private String company;
    private Integer experience;
}
