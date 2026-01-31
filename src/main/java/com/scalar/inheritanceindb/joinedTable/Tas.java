package com.scalar.inheritanceindb.joinedTable;

import jakarta.persistence.Entity;

@Entity(name="jt_tas")
public class Tas extends User{

    private Integer noOfRequest;

    private Integer solvedRequest;
}
