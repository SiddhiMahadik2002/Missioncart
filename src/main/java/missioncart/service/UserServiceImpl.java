package missioncart.service;

import java.time.LocalDateTime;


import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import missioncart.dto.RegisterRequest;
import missioncart.dto.RegisterResponse;
import missioncart.entity.User;
import missioncart.repository.UserRepository;

@Service 
public class UserServiceImpl implements UserService{

   private final UserRepository userRepository;
   private final PasswordEncoder passwordEncoder;

   public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
       this.userRepository =userRepository;
       this.passwordEncoder =passwordEncoder;
   }


   public RegisterResponse registerUser(RegisterRequest request)
{
    if(userRepository.existsByEmail(request.getEmail())){
        throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
    }

    User user =new User();
    user.setName(request.getName());
    user.setEmail(request.getEmail());

    user.setPassword(passwordEncoder.encode(request.getPassword()));

    user.setRole("USER");
    user.setCreatedAt(LocalDateTime.now());

    User savedUser = userRepository.save(user);

    return new RegisterResponse(savedUser.getId(), 
    savedUser.getName(), 
    savedUser.getEmail(),
     "Registration successful");
}    
}
