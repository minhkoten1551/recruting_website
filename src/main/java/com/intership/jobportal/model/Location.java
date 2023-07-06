package com.internship.jobportalfilterapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "locations")
@NoArgsConstructor
@AllArgsConstructor
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer locationID;
    @Column
    private String name;
    @Column
    private LocalDateTime timeCreate;
    @Column
    private Float salary;

}
