package com.alpha.DemoRideWave.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.ExceptionHandler.CustomerNotFoundException;
import com.alpha.DemoRideWave.ExceptionHandler.VehicleNotFoundException;
import com.alpha.DemoRideWave.Ripositories.BookingRepo;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;

@Service
public class CustamerService {
	@Autowired
	private CustomerRepo crepo;
	
	
	
	@Autowired
	private VehicleRepo vehicleRepo;
	@Autowired
	private MailService mailService;
	public ResponceStructure<Customer> saveCustomer(Customer cus) {

	    // Link bookings with customer
	    if (cus.getBookingList() != null) {
	        cus.getBookingList().forEach(b -> b.setCust(cus));
	    }

	    //  Set default values if not provided
	    if (cus.getActiveBookingFlag() == null) {
	        cus.setActiveBookingFlag(false);
	    }

	    cus.setPenaltyCount(0);

	    if (cus.getCurrentLocation() == null) {
	        cus.setCurrentLocation("NOT_SET");
	    }

	   

	    // Save customer
	    Customer savedCustomer = crepo.save(cus);

	    // Prepare response
	    ResponceStructure<Customer> rs = new ResponceStructure<>();
	    rs.setStatusCode(HttpStatus.CREATED.value());
	    rs.setMessage("Customer saved successfully");
	    rs.setData(savedCustomer);

	    // Send mail
	    try {
	        mailService.seeMail(
	            savedCustomer.getEmail(),
	            "Welcome to DemoRideWave",
	            "Hello " + savedCustomer.getName() + ",\n\n" +
	            "Your customer account has been created successfully.\n\n" +
	            "Mobile Number: " + savedCustomer.getMobileNo() + "\n" +
	            "Location: " + savedCustomer.getCurrentLocation() + "\n\n" +
	            "Regards,\nDemoRideWave Team"
	        );
	    } catch (Exception e) {
	        System.out.println("Mail failed: " + e.getMessage());
	    }

	    return rs;
	}



	
	
	
	public ResponceStructure<Customer> findCustomer(long mobileno) {
		
		
		Customer customer = crepo.findByMobileNo(mobileno)
		        .orElseThrow(() -> new RuntimeException("Customer not found"));		
		
		ResponceStructure<Customer> rc=new ResponceStructure<Customer>();
		rc.setStatusCode(HttpStatus.FOUND.value());
		rc.setMessage("CUSTOMER WITH MOB NO: "+mobileno+"FOUND");
		rc.setData(customer);
		
		return rc;
	}
	
	
	
	public ResponceStructure<Customer> deleteCustomer(long mobileno) {
		// TODO Auto-generated method stub
		
		
		Customer customer = crepo.findByMobileNo(mobileno)
		        .orElseThrow(() -> new RuntimeException("Customer not found"));

	
		 
		 
		 crepo.delete(customer);
	    ResponceStructure<Customer> rde=new ResponceStructure<Customer>();
	     rde.setStatusCode(HttpStatus.FOUND.value());
	     rde.setMessage("CUSTOMER WITH MOB NO: "+mobileno+"FOUND");
	     rde.setData(customer);
	     return rde;
		 
		 
	}


	
}
