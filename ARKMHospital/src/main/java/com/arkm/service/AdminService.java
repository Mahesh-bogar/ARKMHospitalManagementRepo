package com.arkm.service;

import java.util.List;
import com.arkm.dto.AdminDto;
import com.arkm.request.AddAdminRequest;
import com.arkm.request.UpdateAdminRequest;

public interface AdminService {

	AdminDto addAdmin(AddAdminRequest request);

	List<AdminDto> getAllAdmins();

	AdminDto getAdminById(Integer adminId);

	AdminDto updateAdmin(Integer adminId, UpdateAdminRequest request);

	void deleteAdmin(Integer adminId);
}
