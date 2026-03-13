package com.bms.DTO;

public class TransferResponseDTO {
	private String fromAccount;
    private String toAccount;
    private double amount;
    private double senderBalance;    // renamed
    private double receiverBalance;  //  renamed
    private String message;
    private String referenceId;
    private String status;
	public String getFromAccount() {
		return fromAccount;
	}
	public void setFromAccount(String fromAccount) {
		this.fromAccount = fromAccount;
	}
	public String getToAccount() {
		return toAccount;
	}
	public void setToAccount(String toAccount) {
		this.toAccount = toAccount;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public double getSenderBalance() {
		return senderBalance;
	}
	public void setSenderBalance(double senderBalance) {
		this.senderBalance = senderBalance;
	}
	public double getReceiverBalance() {
		return receiverBalance;
	}
	public void setReceiverBalance(double receiverBalance) {
		this.receiverBalance = receiverBalance;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getReferenceId() {
		return referenceId;
	}
	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
    

}
