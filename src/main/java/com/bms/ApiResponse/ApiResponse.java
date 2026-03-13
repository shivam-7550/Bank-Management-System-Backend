package com.bms.ApiResponse;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ApiResponse<T> {

	/**
	 * Indicates if the request was processed successfully.
	 */
	private boolean success;

	/**
	 * A human-readable message, usually describing the result or error.
	 */
	private String message;

	/**
	 * The actual data returned by the API. Can be null in case of errors.
	 */
	private T data;

	public ApiResponse(boolean success, String message, T data) {
		super();
		this.success = success;
		this.message = message;
		this.data = data;
	}


}
