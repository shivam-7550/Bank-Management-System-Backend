package com.bms.Admin.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bms.ApiResponse.ApiResponse;
import com.bms.DTO.CustomerAccountDTO;
import com.bms.DTO.CustomerResponseCredentialDTO;
import com.bms.DTO.DepositRequestDTO;
import com.bms.DTO.DepositResponseDTO;
import com.bms.DTO.WithdrawRequestDTO;
import com.bms.DTO.WithdrawResponseDTO;
import com.bms.Services_Admin.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    // ✅ Constructor Injection (Recommended)
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ✅ Browser test endpoint
    @GetMapping
    public String healthCheck() {
        return "Admin API is working";
    }

    // ✅ Create Account
    @PostMapping("/create-account")
    public ResponseEntity<ApiResponse<CustomerResponseCredentialDTO>> createAccount(
            @RequestBody CustomerAccountDTO requestDto) {

        return adminService.createAccount(requestDto);
    }

    // ✅ Deposit
    @PostMapping("/deposit")
    public ResponseEntity<ApiResponse<DepositResponseDTO>> deposit(
            @RequestBody DepositRequestDTO request) {

        return adminService.depositToAccount(request);
    }

    // ✅ Withdraw (FIXED)
    @PostMapping("/withdraw")
    public ResponseEntity<ApiResponse<WithdrawResponseDTO>> withdrawFromAccount(
            @RequestBody WithdrawRequestDTO request) {

        return adminService.withdrawFromAccount(request);
    }
}
