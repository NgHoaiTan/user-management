package com.example.demo.entity;

import com.example.demo.enums.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "users")
@Builder
public class User extends  BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    private String address;

    @Column(columnDefinition = "VARCHAR(10)")
    private String phone;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Builder.Default
    private boolean isDeleted = false;

}
