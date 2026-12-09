package com.vti.spring_buoi1.entity;

import com.vti.spring_buoi1.enums.PositionName;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "position")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Position {
    @Id // khoá chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // == auto_increment
    @Column(name = "position_id") // mapping với cột trong sql
    private Integer id;

    @Column(name = "position_name")
    @Enumerated(EnumType.STRING)
    private PositionName name;

}
