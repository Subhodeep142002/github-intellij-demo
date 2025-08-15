package com.insurance.admin.service;

import com.insurance.admin.dto.UserSummaryResponse;
import com.insurance.common.entity.User;
import com.insurance.common.repository.InsurancePolicyRepository;
import com.insurance.common.repository.UserRepository;
import com.insurance.common.repository.VehicleRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminUserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private VehicleRepository vehicleRepository;
    @Autowired
    private InsurancePolicyRepository policyRepository;

    @Autowired
    private ModelMapper modelMapper;


    public List<UserSummaryResponse> getAllUserSummaries() {
        return userRepository.findAll()
                .stream()
                .map(e->modelMapper.map(e,UserSummaryResponse.class))
                .collect(Collectors.toList());
    }

    public UserSummaryResponse getUserSummaryById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
        return modelMapper.map(user, UserSummaryResponse.class);
    }


}