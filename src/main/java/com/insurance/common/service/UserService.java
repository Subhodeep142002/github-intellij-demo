package com.insurance.common.service;

import com.insurance.common.entity.User;

import java.util.List;

public interface UserService {

	User registerUser(User user);
	
	User getUserById(Long userId);
	
	User getUserByEmail(String email);
	
	List<User> getAllUser();
	
	User updateUser(Long userId, User user);
	
	void deleteUser(Long userId);
}
