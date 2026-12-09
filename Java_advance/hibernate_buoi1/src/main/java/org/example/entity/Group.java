package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "'group'")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Group {
    @Id // khoá chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // == auto_increment
    @Column(name = "group_id") // mapping với cột trong sql
    private Integer id;

    @Column(name = "group_name", length = 100, nullable = false, unique = true) // mapping với cột trong sql
    private String name;

//    @ManyToMany
//    @JoinTable(name = "group_account",
//            joinColumns = {@JoinColumn(referencedColumnName = "group_id")},
//            inverseJoinColumns = { @JoinColumn(referencedColumnName = "account_id")}
//    )
//    private Set<Account> accounts;
}