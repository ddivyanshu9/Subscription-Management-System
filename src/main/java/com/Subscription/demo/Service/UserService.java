package com.Subscription.demo.Service;

import com.Subscription.demo.Models.DTOs.UserRequestDTO;
import com.Subscription.demo.Models.DTOs.UserResponseDTO;
import com.Subscription.demo.Models.Subscription;
import com.Subscription.demo.Models.User;
import com.Subscription.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.*;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserResponseDTO CreateUser(UserRequestDTO dto) {

        List<Subscription> subs = new ArrayList<>();

        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getPassword(),
                subs
        );

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    public List<UserResponseDTO> getAll(){
        List<User> user = userRepository.findAll();
        List<UserResponseDTO> ls = new ArrayList<>();
        for(User u : user) {
            UserResponseDTO temp = new UserResponseDTO(u.getId(), u.getName(), u.getEmail());
            ls.add(temp);
        }
        return ls;
    }
    public UserResponseDTO getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        // update fields
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        User updatedUser = userRepository.save(user);

        return new UserResponseDTO(
                updatedUser.getId(),
                updatedUser.getName(),
                updatedUser.getEmail()
        );
    }
    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }

        userRepository.deleteById(id);
    }



}
