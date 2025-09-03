package org.springbootrestapi.restapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name= "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rollNo;
    @Column (name = "student_name")
    private String name;
    @Column (name ="student_percentage")
    private float percentage;
    @Column (name = "student_branch")
    private String branch;

}
