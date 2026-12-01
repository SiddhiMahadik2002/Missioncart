package missioncart.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter 

public class RegisterRequest {
    
    @NotBlank(message ="Name is required")
    private String name;

    @NotBlank(message ="Email is required")
    @Email(message ="Inavlid email format")
    private String email;

    @NotBlank(message  = "Password is required")
    @Size (min=8, message = "Password must be at least 8 characters long")
    private String password;
}
