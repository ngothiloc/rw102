package com.vti.spring_buoi1.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "Account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Account {
    @Id // khoá chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // == auto_increment
    @Column(name = "account_id") // mapping với cột trong sql
    private Integer id;

    @Column(name = "username", length = 100, nullable = false, unique = true) // mapping với cột trong sql
    private String username;

    @Column(name = "full_name", length = 100, nullable = false) // mapping với cột trong sql
    private String fullName;

    @Column(name = "email", length = 100, nullable = false, unique = true) // mapping với cột trong sql
    private String email;

    @Column(name = "created_date") // mapping với cột trong sql
    @CreationTimestamp
    private String createdDate;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "position_id")
    private Position position;
}
