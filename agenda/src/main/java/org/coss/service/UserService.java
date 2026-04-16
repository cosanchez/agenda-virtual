package org.coss.service;


import org.coss.dto.UserResponse;
import org.coss.entity.Users;
import org.coss.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserResponse> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(u.getUsername(), u.getEmail()))
                .collect(Collectors.toList());
    }

    public Optional<Users> findByUsername(String username){
        return userRepository.findByUsername(username);
    }

}
