package com.pritam.controller;

import com.pritam.dto.*;
import com.pritam.service.AdminService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    // ✅ 1. Register admin (creatorUsername extracted from JWT if available)
    @Operation(
    	    summary = "Register endpoint (public)",
    	    description = "Generates JWT token for authentication"// ❌ disables security for this endpoint
    	)
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> registerAdmin(@RequestBody AdminRequestDTO request) {
        String creatorUsername = null;

        // Try fetching username from SecurityContext
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal())) {
            creatorUsername = authentication.getName();
        }

        AuthResponseDTO response = adminService.registerAdmin(request, creatorUsername);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ✅ 2. Login admin
    @Operation(
    	    summary = "Login endpoint (public)",
    	    description = "Generates JWT token for authentication"// ❌ disables security for this endpoint
    	)
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO request) {
        return ResponseEntity.ok(adminService.login(request));
    }

    // ✅ 3. Get all admins
    @GetMapping
    public ResponseEntity<List<AdminResponseDTO>> getAllAdmins() {
        return ResponseEntity.ok(adminService.getAllAdmins());
    }

    // ✅ 4. Get admin by ID
    @GetMapping("/{id}")
    public ResponseEntity<AdminResponseDTO> getAdminById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(adminService.getAdminById(id));
    }

    // ✅ 5. Update admin details (like password/email)
    @PutMapping("/{id}")
    public ResponseEntity<AdminResponseDTO> updateAdmin(
            @PathVariable("id") Long id,
            @RequestBody AdminRequestDTO updateDTO) {
        return ResponseEntity.ok(adminService.updateAdmin(id, updateDTO));
    }

    // ✅ 6. Delete admin (only for SUPER_ADMIN ideally)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteAdmin(@PathVariable("id") Long id) {
        adminService.deleteAdmin(id);
        return ResponseEntity.ok("Admin deleted successfully!");
    }
}
