package com.bms.Services_Admin;

import org.springframework.http.ResponseEntity;

import com.bms.ApiResponse.ApiResponse;
import com.bms.DTO.CustomerAccountDTO;
import com.bms.DTO.CustomerResponseCredentialDTO;
import com.bms.DTO.DepositRequestDTO;
import com.bms.DTO.DepositResponseDTO;
import com.bms.DTO.WithdrawRequestDTO;
import com.bms.DTO.WithdrawResponseDTO;

public interface AccountService {
	
	 /**
     * Creates a new account for the customer.
     *
     * @param requestDto the DTO containing customer and account creation data
     * @return ApiResponse containing status and created account/customer data
     */
	public ResponseEntity<ApiResponse<CustomerResponseCredentialDTO>> createAccount(CustomerAccountDTO requestcreateaccount);
    public ResponseEntity<ApiResponse<DepositResponseDTO>> depositToAccount(DepositRequestDTO request);
    
    
    //implement feature measn after some days 
	//public ResponseEntity<ApiResponse<TransferResponseDTO>> transferMoney(TransferRequestDTO request) ;


	public ResponseEntity<ApiResponse<WithdrawResponseDTO>> withdrawFromAccount(WithdrawRequestDTO request) ;

    

}
