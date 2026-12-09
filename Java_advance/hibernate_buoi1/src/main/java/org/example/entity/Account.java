package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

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
    private int id;

    @Column(name = "username", length = 100, nullable = false, unique = true) // mapping với cột trong sql
    private String username;

    @Column(name = "full_name", length = 100, nullable = false) // mapping với cột trong sql
    private String full_name;

    @Column(name = "email", length = 100, nullable = false, unique = true) // mapping với cột trong sql
    private String email;

    @ManyToOne //day la quan he 1 nhieu voi department
    @JoinColumn(name = "department_id")
    private Department department;
//
//    @ManyToMany(mappedBy = "group_account")
//    private Set<Group> groups;

    @Override
    public String toString() {
        return "Account{" +
                "email='" + email + '\'' +
                ", full_name='" + full_name + '\'' +
                ", username='" + username + '\'' +
                ", id=" + id +
                '}';
    }
}
