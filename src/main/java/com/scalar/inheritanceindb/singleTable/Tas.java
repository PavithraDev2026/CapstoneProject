package com.scalar.inheritanceindb.singleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name="st_tas")
@DiscriminatorValue("tas")
public class Tas extends User{

    private Integer noOfRequest;

    private Integer solvedRequest;
}
