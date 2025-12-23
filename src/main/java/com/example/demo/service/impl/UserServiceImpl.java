package com.example.demo.service.impl;

import com.example.demo.dto.PaginationDetail;
import com.example.demo.dto.PaginationResponse;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.enums.Gender;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.IUserService;
import com.example.demo.specification.UserSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    @Override
    public UserDto createUser(UserDto userDto) {
        Optional<User> existingActiveUser = userRepository.findByEmailAndIsDeleted(userDto.getEmail(), false);
        if(existingActiveUser.isPresent()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        }

        Optional<User> existingDeletedUser = userRepository.findByEmailAndIsDeleted(userDto.getEmail(), true);

        User user;
        if(existingDeletedUser.isPresent()){
            user = existingDeletedUser.get();
            user.setFullName(userDto.getFullName());
            user.setPhone(userDto.getPhone());
            user.setGender(userDto.getGender());
            user.setAddress(userDto.getAddress());
            user.setDeleted(false);
        } else {
            user = User.builder()
                    .email(userDto.getEmail())
                    .fullName(userDto.getFullName())
                    .phone(userDto.getPhone())
                    .gender(userDto.getGender())
                    .address(userDto.getAddress())
                    .build();
        }

        User savedUser = userRepository.save(user);

        return UserDto.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .fullName(savedUser.getFullName() != null ? savedUser.getFullName() : "")
                .phone(savedUser.getPhone())
                .address(savedUser.getAddress() != null ? savedUser.getAddress() : "")
                .gender(savedUser.getGender()).build();
    }

    @Override
    public UserDto getUserById(UUID id) {
        User user = userRepository.findByIdAndIsDeleted(id, false)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        return UserDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .phone(user.getPhone())
                .address(user.getAddress())
                .gender(user.getGender()).build();
    }

    @Override
    public PaginationResponse<UserDto> getAllUsers(String keyword,Gender gender,Boolean isDeleted, Pageable pageable) {
        Specification<User> spec = UserSpecification.filterUsers(keyword, gender, isDeleted);
        Page<User> users = userRepository.findAll(spec, pageable);

        List<UserDto> data = users.getContent().stream().map(user -> UserDto.builder()
                .id(user.getId())
                .gender(user.getGender())
                .phone(user.getPhone())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .address(user.getAddress())
                .isDeleted(user.isDeleted()).build()).toList();

        PaginationDetail paginationDetail = PaginationDetail.builder()
                .page(users.getNumber())
                .size(users.getSize())
                .totalElements(users.getTotalElements())
                .totalPages(users.getTotalPages())
                .hasNext(users.hasNext())
                .hasPrevious(users.hasPrevious())
                .build();
        return PaginationResponse.<UserDto>builder().data(data).paginationDetail(paginationDetail).build();
    }

    @Override
    public UserDto updateUserByID(UUID id, UserDto userDto) {
        User user = userRepository.findByIdAndIsDeleted(id, false)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (userDto.getFullName() != null) {
            user.setFullName(userDto.getFullName());
        }
        if (userDto.getPhone() != null) {
            user.setPhone(userDto.getPhone());
        }
        if (userDto.getGender() != null) {
            user.setGender(userDto.getGender());
        }
        if (userDto.getAddress() != null) {
            user.setAddress(userDto.getAddress());
        }
        if (userDto.getEmail() != null) {
            user.setEmail(userDto.getEmail());
        }

        User savedUser = userRepository.save(user);

        return UserDto.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .fullName(savedUser.getFullName())
                .phone(savedUser.getPhone())
                .address(savedUser.getAddress())
                .gender(savedUser.getGender()).build();
    }

    @Override
    public void deletedUser(UUID id) {
        User existingUser = userRepository.findByIdAndIsDeleted(id, false)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found or already deleted"));
        existingUser.setDeleted(true);
        userRepository.save(existingUser);
    }
}
