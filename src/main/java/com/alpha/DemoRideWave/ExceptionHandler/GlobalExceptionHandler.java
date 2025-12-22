package com.alpha.DemoRideWave.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.DemoRideWave.ResponceStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DriverNotFoundException.class)
	public ResponceStructure<String>  driverNotFoundExhandller(){
		 ResponceStructure<String> rs=new  ResponceStructure<String>();
		 
		 rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("Student Not Found");
			rs.setData("Student Not Found");
			return rs;
	}
	
	@ExceptionHandler(VehicleNotFoundException.class)
	public ResponceStructure<String>  vehiclNotFoundExhandller(){
		 ResponceStructure<String> rs=new  ResponceStructure<String>();
		 
		 rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("Vehicel Not Found");
			rs.setData("Vehicel Not Found");
			return rs;
	}
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponceStructure<String>  customerNotFoundExhandller(){
		 ResponceStructure<String> rs=new  ResponceStructure<String>();
		 
		 rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("Customer Not Found");
			rs.setData("Customer Not Found");
			return rs;
	}
	
	@ExceptionHandler(VehicleNotFound.class)
	public ResponceStructure<String>  VehicleNotFoundException(){
		 ResponceStructure<String> rs=new  ResponceStructure<String>();
		 
		 rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("Vehicle Not Found In you CurrentCity");
			rs.setData("Vehicle Not Found");
			return rs;
	}
	
	
	
	@ExceptionHandler(BookingNotFoundException.class)
	public ResponceStructure<String>  BookingNotFoundException(){
		 ResponceStructure<String> rs=new  ResponceStructure<String>();
		 
		 rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("Booking Not Found In you CurrentCity");
			rs.setData("Booking not Active");
			return rs;
	}
	
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponceStructure<String> handleResourceNotFoundException(ResourceNotFoundException ex) {
	    ResponceStructure<String> rs = new ResponceStructure<>();
	    
	    rs.setStatusCode(HttpStatus.NOT_FOUND.value());  // Use 404 for resource not found
	    rs.setMessage("Resource Not Found");
	    rs.setData(ex.getMessage());  // Include exception message for details
	    
	    return rs;
	}
	
	
	
	
	
	
	
	

}
