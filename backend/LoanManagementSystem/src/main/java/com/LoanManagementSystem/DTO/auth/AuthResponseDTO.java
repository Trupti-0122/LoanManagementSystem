package com.LoanManagementSystem.DTO.auth;

import com.LoanManagementSystem.Enums.RoleName;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {

    private String token;

    private String tokenType;

    private Long userId;

    private String username;

    private String email;

    private RoleName roleName;

}