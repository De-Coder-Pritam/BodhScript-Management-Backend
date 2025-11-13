package com.pritam.service;

import com.pritam.dto.*;
import java.util.List;

public interface AdminService {
	AuthResponseDTO registerAdmin(AdminRequestDTO request, String creatorUsername);
    AuthResponseDTO login(AuthRequestDTO request);
    List<AdminResponseDTO> getAllAdmins();
    AdminResponseDTO getAdminById(Long id);
    AdminResponseDTO updateAdmin(Long id, AdminRequestDTO updateDTO);
    void deleteAdmin(Long id);
}
