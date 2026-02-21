package az.nush.services;

import az.nush.dtos.auth.RegisterDto;
import az.nush.dtos.auth.UserLoggedDto;
import az.nush.models.User;

public interface UserService {
    void register(RegisterDto registerDto);
    User findByLoggedUser(String email);
    User findUserById(Long userId);
    User findUserByEmail(String email);
    UserLoggedDto getLoggedUserInfo(String email);


}