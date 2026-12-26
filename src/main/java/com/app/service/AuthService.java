package com.app.service;

import com.app.exception.UserException;
import com.app.payload.dto.UserDTO;
import com.app.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse login(String username, String password) throws UserException;

    AuthResponse signup(UserDTO req) throws UserException;

    void createPasswordResetToken(String email) throws UserException;

    void resetPassword(String token, String password) throws Exception;
}
