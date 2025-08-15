package com.insurance.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PolicyStatsResponse {
	private long totalPolicy;
	private long activePolicy;
	private long expirePolicy;
	private long motorPolicy;
	private long travelPolicy;

}