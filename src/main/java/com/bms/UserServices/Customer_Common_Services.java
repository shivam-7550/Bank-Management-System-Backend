package com.bms.UserServices;

import org.springframework.http.ResponseEntity;

import com.bms.ApiResponse.ApiResponse;
import com.bms.DTO.TransferRequestDTO;
import com.bms.DTO.TransferResponseDTO;

public interface Customer_Common_Services {
	public ResponseEntity<ApiResponse<TransferResponseDTO>> transferMoney(TransferRequestDTO transferDTO);

}
