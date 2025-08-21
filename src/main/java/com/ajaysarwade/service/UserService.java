package com.ajaysarwade.service;

import com.ajaysarwade.model.User;

public interface UserService {

    User findUserByJwtToken(String jwt) throws Exception;

    User findUserByEmail(String email) throws Exception;



}
