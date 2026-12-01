package missioncart.service;

import missioncart.dto.RegisterRequest;
import missioncart.dto.RegisterResponse;

public interface UserService{
    RegisterResponse registerUser(RegisterRequest request);
}
