package com.lms.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lms.api.client.DataServiceClient;
import com.lms.api.dto.UserDto;

@Service
public class AuthService {
	
	@Autowired
    private DataServiceClient dataServiceClient;

    public UserDto getUser(String username) {
        return dataServiceClient.getUserByUsername(username);
    }


}
