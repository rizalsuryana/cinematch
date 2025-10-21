package com.enigmacamp.lc.service;

import com.enigmacamp.lc.entity.User;
import com.enigmacamp.lc.entity.UserRole;
import com.enigmacamp.lc.exception.ResourceDuplicateException;
import com.enigmacamp.lc.model.request.UserRequest;
import com.enigmacamp.lc.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    //method
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        return null;
        return  userRepository.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("username or password wrong !"));
    }

    //save user + diambil dari student
    public User createStudentUser(UserRequest request){
        isUserExist(request);

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(UserRole.USER)
                .enabled(true)
                .build();

        return userRepository.saveAndFlush(user);

    }


    private void isUserExist(UserRequest request) {
        if (request.getId() != null) {
            if (userRepository.existsByUsernameAndIdNot(request.getUsername(), request.getId())) {
                throw new ResourceDuplicateException("username already exist" + request.getUsername());
            }
        } else {
            if (userRepository.existsByUsername(request.getUsername())) {
                throw new ResourceDuplicateException("Email already exists");
            }
        }
    }
}
