
package com.alpha.DemoRideWave.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.DriverEn;
import com.alpha.DemoRideWave.ExceptionHandler.DriverNotFoundException;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.DriverRepo;

@Service
public class SeeActiveBookingService {

    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private DriverRepo driverRepo;
    
//-------------------Active booking Customer------------------
    public ResponceStructure<Booking> ActiveBookingService(Long mobile) {

        ResponceStructure<Booking> rs = new ResponceStructure<>();

        // 1️⃣ Find Customer by Mobile
        Optional<Customer> optionalCustomer = customerRepo.findByMobileNo(mobile);

        if (optionalCustomer.isEmpty()) {
            rs.setMessage("Customer not found");
            rs.setStatusCode(HttpStatus.NOT_FOUND.value());
            rs.setData(null);
            return rs;
        }

        Customer customer = optionalCustomer.get();

        // 2️⃣ Get Booking List
        List<Booking> bookingList = customer.getBookingList();

        if (bookingList == null || bookingList.isEmpty()) {
            rs.setMessage("No bookings found for this customer");
            rs.setStatusCode(HttpStatus.OK.value());
            rs.setData(null);
            return rs;
        }

        Booking activeBooking = null;

        // 3️ Find ACTIVE booking + check activebookingFlag
        for (Booking b : bookingList) {

            if ("ACTIVE".equalsIgnoreCase(b.getStatus())) {

                if (Boolean.TRUE.equals(b.getActivebookingFlag())) {
                   
                    activeBooking = b;
                    break;
                } else {
                   
                    activeBooking = null;
                    break;
                }
            }
        }

        // 4️ Response handling
        if (activeBooking == null) {
            rs.setMessage("No active booking found");
            rs.setStatusCode(HttpStatus.OK.value());
            rs.setData(null);
        } else {
            rs.setMessage("Active booking found");
            rs.setStatusCode(HttpStatus.OK.value());
            rs.setData(activeBooking);
        }

        return rs;
    }
  //-------------------Active booking Customer------------------
    
   
	public ResponceStructure<Booking> seeActiveDriver(Long mobile) {
		// TODO Auto-generated method stub
		 ResponceStructure<Booking> rs = new ResponceStructure<>();

	        // 1️ Find Driver by Mobile
	        Optional<DriverEn> optionalDriver = driverRepo.findByMobileNo(mobile);

	        if (optionalDriver.isEmpty()) {
	            rs.setMessage("Driver not found");
	            rs.setStatusCode(HttpStatus.NOT_FOUND.value());
	            rs.setData(null);
	            return rs;
	        }

	        DriverEn driver = optionalDriver.get();

	        // 2️ Get Booking List
	        List<Booking> bookingList = driver.getBookingList();

	        if (bookingList == null || bookingList.isEmpty()) {
	            rs.setMessage("No bookings found for this driver");
	            rs.setStatusCode(HttpStatus.OK.value());
	            rs.setData(null);
	            return rs;
	        }

	        Booking activeBooking = null;

	        // 3️ Find ACTIVE booking + check activebookingFlag
	        for (Booking b : bookingList) {

	            if ("ACTIVE".equalsIgnoreCase(b.getStatus())
	                    && Boolean.TRUE.equals(b.getActivebookingFlag())) {

	                activeBooking = b;
	                break;
	            }
	        }

	        // 4️ Response handling
	        if (activeBooking == null) {
	            rs.setMessage("No active booking found for driver");
	            rs.setStatusCode(HttpStatus.OK.value());
	            rs.setData(null);
	        } else {
	            rs.setMessage("Active booking found for driver");
	            rs.setStatusCode(HttpStatus.OK.value());
	            rs.setData(activeBooking);
	        }

	        return rs;
	}


	
}
