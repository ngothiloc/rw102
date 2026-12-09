package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "Department")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Department {
    @Id // khoá chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // == auto_increment
    @Column(name = "department_id") // mapping với cột trong sql
    private Integer id;

    @Column(name = "department_name", length = 100, nullable = false, unique = true) // mapping với cột trong sql
    private String name;

    @OneToMany(mappedBy = "department", fetch = FetchType.EAGER)
    List<Account> accounts;
}