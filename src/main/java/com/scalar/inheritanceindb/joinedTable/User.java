package com.scalar.inheritanceindb.joinedTable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@Getter
@Setter
@Entity(name="jt_user")
@Inheritance(strategy= InheritanceType.JOINED)
public class User {

    @Id
    private UUID id;

    private String name;
}
