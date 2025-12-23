package com.example.demo.controller;

import com.example.demo.dto.PaginationResponse;
import com.example.demo.dto.UserDto;
import com.example.demo.enums.Gender;
import com.example.demo.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        UserDto response = userService.createUser(userDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<PaginationResponse<UserDto>> getAllUsers(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Gender gender,
            @RequestParam(required = false) Boolean isDeleted,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        PaginationResponse<UserDto> response = userService.getAllUsers(keyword, gender, isDeleted, pageable);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable UUID id) {
        UserDto response = userService.getUserById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUserById(@PathVariable UUID id, @RequestBody UserDto userDto) {
        return new ResponseEntity<>(userService.updateUserByID(id, userDto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        userService.deletedUser(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
