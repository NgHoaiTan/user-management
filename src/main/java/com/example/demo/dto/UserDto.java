package com.example.demo.dto;

import com.example.demo.enums.Gender;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {

    private UUID id;

    private String fullName;

    private String email;

    private String phone;

    private String address;

    private Gender gender;

    private Boolean isDeleted;
}
