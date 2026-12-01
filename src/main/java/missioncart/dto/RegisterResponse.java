package missioncart.dto;

import lombok.*;

@Getter 
@AllArgsConstructor 

public class RegisterResponse{
    
    private Long id;
    private String name;
    private String email;
    private String message;
}