package com.splitwise.service;

import com.splitwise.dto.UserCreateRequestDTO;
import com.splitwise.exception.OperationNotAllowedException;
import com.splitwise.model.User;

public interface UserService {

    User createUser(UserCreateRequestDTO userCreateRequestDTO);

    boolean deleteUser(long userId) throws OperationNotAllowedException;

}
