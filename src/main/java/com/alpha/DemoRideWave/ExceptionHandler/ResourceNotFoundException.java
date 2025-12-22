package com.alpha.DemoRideWave.ExceptionHandler;

public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException(String message) {
		super(message);
	}

}
