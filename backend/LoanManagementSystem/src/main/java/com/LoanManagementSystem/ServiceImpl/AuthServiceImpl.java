package com.LoanManagementSystem.ServiceImpl;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

 
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import com.LoanManagementSystem.DTO.ApiResponse;
import com.LoanManagementSystem.DTO.auth.AuthResponseDTO;
import com.LoanManagementSystem.DTO.auth.LoginRequestDTO;
import com.LoanManagementSystem.Entity.User;
import com.LoanManagementSystem.Exception.ResourceNotFoundException;

 
import com.LoanManagementSystem.DTO.auth.RegisterRequestDTO;
import com.LoanManagementSystem.Entity.Role;
 
import com.LoanManagementSystem.Enums.RoleName;
import com.LoanManagementSystem.Exception.ResourceAlreadyExistsException;
 
import com.LoanManagementSystem.Repository.RoleRepository;
import com.LoanManagementSystem.Repository.UserRepository;
import com.LoanManagementSystem.Security.JwtService;
import com.LoanManagementSystem.Service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final ModelMapper modelMapper;
    
    @Override
    public ApiResponse<String> register(RegisterRequestDTO request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResourceAlreadyExistsException("Username already exists.");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException("Email already exists.");
        }

        Role customerRole = roleRepository.findByRoleName(RoleName.CUSTOMER)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Default CUSTOMER role not found."));

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(customerRole)
                .enabled(true)
                .accountNonLocked(true)
                .build();

        userRepository.save(user);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Registration completed successfully.")
                .data("User account created.")
                .build();
    }

    @Override
    @Transactional
    public ApiResponse<AuthResponseDTO> login(LoginRequestDTO request) {

        // Authenticate username & password
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        // Get authenticated user
        User user = (User) authentication.getPrincipal();

        // Update last login
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        // Generate JWT Token
        String token = jwtService.generateToken(user);

        // Prepare Response DTO
        AuthResponseDTO response = AuthResponseDTO.builder()
                .token(token)
                .tokenType("Bearer")
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .roleName(user.getRole().getRoleName())
                .build();

        return ApiResponse.<AuthResponseDTO>builder()
                .success(true)
                .message("Login successful.")
                .data(response)
                .build();
    }

}
