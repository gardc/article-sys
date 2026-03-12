package com.gardc.articlesys.service;

import com.gardc.articlesys.dto.UserRequest;
import com.gardc.articlesys.dto.UserResponse;
import com.gardc.articlesys.model.AccessRight;
import com.gardc.articlesys.model.AppUser;
import com.gardc.articlesys.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserResponse> findAll() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    public UserResponse findById(Long id) {
        return userRepository.findById(id)
                .map(UserResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
    }

    @Transactional
    public UserResponse create(UserRequest request) {
        AppUser user = new AppUser();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setAccessRight(request.accessRight() != null ? request.accessRight() : AccessRight.USER);
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional
    public UserResponse update(Long id, UserRequest request) {
        AppUser user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        user.setUsername(request.username());
        user.setEmail(request.email());
        if (request.accessRight() != null) {
            user.setAccessRight(request.accessRight());
        }
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
