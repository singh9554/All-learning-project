package com.cfs.mapping.Entity;

import jakarta.persistence.*;

import java.util.*;

@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL)
    private List<Student>  students = new ArrayList<>();
}
