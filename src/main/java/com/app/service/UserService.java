package com.app.service;

import com.app.entity.User;
import com.app.payload.dto.UserDTO;

import java.util.List;

public interface UserService {

    public User getCurrentUser() throws Exception;

    public List<UserDTO> getAllUsers();


}
