package com.insurance.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserSummaryResponse {
	private Long userId;
	private String name;
	private String email;
	private int totalVehicle;
	private int totalPolicy;

}