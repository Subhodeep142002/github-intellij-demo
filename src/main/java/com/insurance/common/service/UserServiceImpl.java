package com.insurance.common.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.common.entity.User;
import com.insurance.common.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{

	private UserRepository userRepository;
	
	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public User registerUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public User getUserById(Long userId) {
		return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with Id: "+userId));
	}

	@Override
	public User getUserByEmail(String email) {
		return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found by email: "+email));
	}

	@Override
	public List<User> getAllUser() {
		return userRepository.findAll();
	}

	@Override
	public User updateUser(Long userId, User updateUser) {
		User existingUser= getUserById(userId);
		existingUser.setName(updateUser.getName());
		existingUser.setEmail(updateUser.getEmail());
		existingUser.setPassword(updateUser.getPassword());
		existingUser.setRole(updateUser.getRole());
		
		return userRepository.save(existingUser);
	}

	@Override
	public void deleteUser(Long userId) {
		userRepository.deleteById(userId);
		
	}
	
	
}
