package com.bms.CustomerController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bms.ApiResponse.ApiResponse;
import com.bms.DTO.TransferRequestDTO;
import com.bms.DTO.TransferResponseDTO;
import com.bms.UserServices.CustomerServiceImpl;

@RestController
@RequestMapping("/Customer_Api")
public class CustomerControllers {
	 // Injecting CustomerServiceImpl to handle business logic
    @Autowired
    private CustomerServiceImpl customerservice;

    // Endpoint to handle transfer money requests (HTTP POST)
    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<TransferResponseDTO>> transferMoney(@RequestBody TransferRequestDTO transferDTO) {
        
        // Delegating the transferMoney logic to service layer
        ResponseEntity<ApiResponse<TransferResponseDTO>> response = customerservice.transferMoney(transferDTO);

        // Returning the response received from service
        return response;
    }

}
