package com.insurance.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApproveClaimRequest {
	private Long claimId;
	private boolean approved;
	private String remarks;

}