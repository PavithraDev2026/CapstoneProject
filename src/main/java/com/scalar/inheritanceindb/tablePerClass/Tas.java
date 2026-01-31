package com.scalar.inheritanceindb.tablePerClass;

import jakarta.persistence.Entity;

@Entity
public class Tas extends User {

    private Integer noOfRequest;

    private Integer solvedRequest;
}
