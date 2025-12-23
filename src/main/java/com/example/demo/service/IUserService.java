package com.example.demo.service;

import com.example.demo.dto.PaginationResponse;
import com.example.demo.dto.UserDto;
import com.example.demo.enums.Gender;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IUserService {
    UserDto createUser(UserDto userDto);

    UserDto getUserById(UUID id);

    PaginationResponse<UserDto> getAllUsers(String keyword, Gender gender, Boolean isDeleted, Pageable pageable);

    UserDto updateUserByID(UUID id, UserDto userDto);

    void deletedUser(UUID id);
}
