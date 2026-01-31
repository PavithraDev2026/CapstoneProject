package com.scalar.inheritanceindb.joinedTable;

import jakarta.persistence.Entity;

@Entity(name="jt_mentor")
public class Mentor extends User{
    private String company;
    private Integer experience;
}
