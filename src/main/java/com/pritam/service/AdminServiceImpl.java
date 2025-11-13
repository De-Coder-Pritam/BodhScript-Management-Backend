package com.pritam.service;

import com.pritam.dto.*;
import com.pritam.entity.*;
import com.pritam.exception.ResourceNotFoundException;
import com.pritam.mapper.AdminMapper;
import com.pritam.repository.AdminRepository;
import com.pritam.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Value("${admin.bootstrap.secret.question:What is the Bodh Script secret key?}")
    private String bootstrapSecretQuestion;

    @Value("${admin.bootstrap.secret.answer.hash:}")
    private String bootstrapSecretAnswerHash;

    // ✅ Register Admin
    @Override
    public AuthResponseDTO registerAdmin(AdminRequestDTO request, String creatorUsername) {
        if (adminRepository.existsByUsernameIgnoreCase(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists.");
        }
        if (adminRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists.");
        }

        long adminCount = adminRepository.count();
        Admin admin = AdminMapper.toEntity(request);

        if (adminCount == 0) {
            // Bootstrap admin creation
            if (request.getSecretAnswer() == null) {
                throw new IllegalArgumentException("Secret answer is required for first admin creation.");
            }
            if (!passwordEncoder.matches(request.getSecretAnswer(), bootstrapSecretAnswerHash)) {
                throw new IllegalArgumentException("Invalid secret answer for bootstrap admin creation.");
            }
            admin.setRole(AdminRole.SUPER_ADMIN);
            admin.setCreatedBy(null);
        } else {
            if (creatorUsername != null && !creatorUsername.isBlank()) {
                // Created by another logged-in admin
                Admin creator = adminRepository.findByUsernameIgnoreCase(creatorUsername)
                        .orElseThrow(() -> new ResourceNotFoundException("Creator admin not found."));
                admin.setRole(AdminRole.ADMIN);
                admin.setCreatedBy(creator.getId());
            } 
            // ✅ Allow registration using secret answer even when admins exist
            else if (request.getSecretAnswer() != null &&
                     passwordEncoder.matches(request.getSecretAnswer(), bootstrapSecretAnswerHash)) {
                admin.setRole(AdminRole.SUPER_ADMIN);
                admin.setCreatedBy(null); // System/secret registration
            } 
            else {
                throw new IllegalArgumentException("Only an existing admin or valid secret answer can create a new admin.");
            }
        }

        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        if (request.getSecretAnswer() != null) {
            admin.setSecretAnswerHash(passwordEncoder.encode(request.getSecretAnswer()));
        }

        admin.setCreatedAt(Instant.now());
        Admin saved = adminRepository.save(admin);
        String token = jwtUtil.generateToken(saved.getUsername(), saved.getRole().name());
        return AuthResponseDTO.builder()
        		.adminId(saved.getId())
                .token(token)
                .tokenType("Bearer")
                .expiresIn(jwtUtil.getExpirationMillis())
                .build();
        
    }

    // ✅ Login Admin
    @Override
    public AuthResponseDTO login(AuthRequestDTO request) {
        Admin admin = adminRepository.findByEmailIgnoreCase(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid username or password."));

        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password.");
        }

        String token = jwtUtil.generateToken(admin.getUsername(), admin.getRole().name());
        return AuthResponseDTO.builder()
        		.adminId(admin.getId())
                .token(token)
                .tokenType("Bearer")
                .expiresIn(jwtUtil.getExpirationMillis())
                .build();
    }

    // ✅ Get All Admins
    @Override
    public List<AdminResponseDTO> getAllAdmins() {
        return adminRepository.findAll()
                .stream()
                .map(AdminMapper::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get Admin By ID
    @Override
    public AdminResponseDTO getAdminById(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + id));
        return AdminMapper.toResponse(admin);
    }

    // ✅ Update Admin (password, email, or role)
    @Override
    public AdminResponseDTO updateAdmin(Long id, AdminRequestDTO updateDTO) {
        Admin existing = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + id));

        if (updateDTO.getEmail() != null && !updateDTO.getEmail().isBlank()) {
            existing.setEmail(updateDTO.getEmail());
        }

        if (updateDTO.getPassword() != null && !updateDTO.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(updateDTO.getPassword()));
        }

        if (updateDTO.getRole() != null) {
            existing.setRole(updateDTO.getRole());
        }

        Admin updated = adminRepository.save(existing);
        return AdminMapper.toResponse(updated);
    }

    // ✅ Delete Admin
    @Override
    public void deleteAdmin(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + id));
        adminRepository.delete(admin);
    }
}
