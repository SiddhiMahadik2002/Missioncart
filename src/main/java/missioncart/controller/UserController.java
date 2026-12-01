package missioncart.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import missioncart.dto.RegisterRequest;
import missioncart.dto.RegisterResponse;
import missioncart.service.UserService;

@RestController 
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService =userService;
    }

   @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request){
        RegisterResponse response = userService.registerUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
}
