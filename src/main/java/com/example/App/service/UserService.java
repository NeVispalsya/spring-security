package com.example.App.service;

import com.example.App.dto.UserRegistrationDto;
import com.example.App.entity.Role;
import com.example.App.entity.User;
import com.example.App.repository.RoleRepository;
import com.example.App.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public Long registration(UserRegistrationDto dto){
        if(checkUserByEmail(dto.email())){
            throw new RuntimeException("Этот email занят");
        }else{
            User user = new User();
            user.setName(dto.name());
            user.setEmail(dto.email());
            user.setPassword(passwordEncoder.encode(dto.password()));
            user.setPhone(dto.phone());
            List<Role> roles = new ArrayList<>();
            Optional<Role> role = roleRepository.findById(1L);
            if (role.isPresent()){
                roles.add(role.get());
                user.setRoles(roles);
            }
            return userRepository.save(user).getId();
        }
    }

    public List<User> findAllUsers(){
        return userRepository.findAll();
    }

    public boolean checkUserByEmail(String email){
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isEmpty()){
            return false;
        }else{
            return true;
        }
    }
}
