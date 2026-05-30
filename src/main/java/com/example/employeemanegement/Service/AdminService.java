package com.example.employeemanegement.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.employeemanegement.Exception.UserException;
import com.example.employeemanegement.model.Admin;
import com.example.employeemanegement.model.OtpRecord;
import com.example.employeemanegement.repository.AdminRepository;
import com.example.employeemanegement.repository.otpRepository;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final otpRepository otpRepository;

    public AdminService(AdminRepository adminRepository,
                            otpRepository otpRepository) {
        this.adminRepository = adminRepository;
        this.otpRepository = otpRepository;
    }
    @Transactional
    public void signUp(Admin admin) {
        Optional<Admin> existingAdmin = adminRepository.findByContect_no(admin.getContect_no());

        if (existingAdmin.isPresent()) {
            Admin savedAdmin = existingAdmin.get();
            if (savedAdmin.isActive()) {
                throw new UserException("Contact number already registered");
            }

            updateAdminDetails(savedAdmin, admin);
            savedAdmin.setActive(true);
            adminRepository.save(savedAdmin);
            return;
        }

        admin.setActive(true);
        adminRepository.save(admin);
    }
    public void sendOtp(String contactNo) {
        if (contactNo == null || contactNo.isBlank()) {
            throw new UserException("Contact number cannot be null or empty");
        }

        Admin admin = adminRepository.findByContect_no(contactNo)
                .orElseThrow(() -> new UserException("Phone number not registered"));
        if (!admin.isActive()) {
            throw new UserException("Admin account is deactivated");
        }

        int otp = new Random().nextInt(9000) + 1000;

        OtpRecord record = otpRepository.findByPhoneNumber(contactNo)
                .orElse(new OtpRecord());

        record.setPhoneNumber(contactNo);
        record.setOtpCode(String.valueOf(otp));
        record.setExpiryTime(LocalDateTime.now().plusMinutes(2));

        otpRepository.save(record);

        System.out.println("OTP for " + contactNo + " is: " + otp);
    }

    public Integer verifyOtp(String contactNo, String otp) {
        OtpRecord record = otpRepository.findByPhoneNumber(contactNo)
                .orElseThrow(() -> new UserException("OTP not found"));

        if (record.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new UserException("OTP expired");
        }

        if (!record.getOtpCode().equals(otp)) {
            throw new UserException("Invalid OTP");
        }

        otpRepository.delete(record);

        Admin admin = adminRepository.findByContect_no(contactNo)
                .orElseThrow(() -> new UserException("Phone number not registered"));
        if (!admin.isActive()) {
            throw new UserException("Admin account is deactivated");
        }

        return admin.getId();
    }
    public void deleteAdmin(Integer adminId) {
        Admin admin = getActiveAdmin(adminId);
        admin.setActive(false);
        adminRepository.save(admin);
    }

    private Admin getActiveAdmin(Integer adminId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new UserException("Admin Not Found"));
        if (!admin.isActive()) {
            throw new UserException("Admin account is deactivated");
        }
        return admin;
    }

    private void updateAdminDetails(Admin savedAdmin, Admin requestAdmin) {
        savedAdmin.setName(requestAdmin.getName());
        savedAdmin.setPassword(requestAdmin.getPassword());
        savedAdmin.setEmail(requestAdmin.getEmail());
        savedAdmin.setBusinessName(requestAdmin.getBusinessName());
    }
}

