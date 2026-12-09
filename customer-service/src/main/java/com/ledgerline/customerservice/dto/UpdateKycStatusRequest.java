package com.ledgerline.customerservice.dto;

import lombok.Data;

@Data
public class UpdateKycStatusRequest {
    private String kycStatus; // e.g., PENDING, VERIFIED, FAILED
}
