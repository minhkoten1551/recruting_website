//package com.internship.jobportal.model.meeting;
//
//import com.internship.jobportal.model.cv.Application;
//import jakarta.persistence.*;
//
//import java.io.Serializable;
//import java.util.Set;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Entity
//@Table(name = "status")
//public class Status implements Serializable {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id", updatable = false, nullable = false)
//    private Long id;
//
//    @Column(name = "status", updatable = false, nullable = false)
//    private String status;
//
//    @OneToMany(mappedBy = "status", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Set<Meeting> meetings;
//
//    @OneToMany(mappedBy = "status", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Set<Application> applications;
//}
