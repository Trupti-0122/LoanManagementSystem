package com.LoanManagementSystem.Service;

import com.LoanManagementSystem.DTO.ApiResponse;
import com.LoanManagementSystem.DTO.auth.AuthResponseDTO;
import com.LoanManagementSystem.DTO.auth.LoginRequestDTO;
import com.LoanManagementSystem.DTO.auth.RegisterRequestDTO;

public interface AuthService {

    ApiResponse<String> register(RegisterRequestDTO request);

    ApiResponse<AuthResponseDTO> login(LoginRequestDTO request);

}