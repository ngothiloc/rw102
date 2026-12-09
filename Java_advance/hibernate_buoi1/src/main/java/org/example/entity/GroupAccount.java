package org.example.entity;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "group_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class GroupAccount {
    @Id // khoá chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // == auto_increment
    @Column(name = "group_account_id") // mapping với cột trong sql
    private Integer id;

    @ManyToOne
    private Account account;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    @Column(name = "join_date")
    private Date join_date;

    @Column(name = "nickname")
    private String nickname;

}
