package com.alpha.DemoRideWave.Service;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.PaymentDTO;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.DriverEn;
import com.alpha.DemoRideWave.ExceptionHandler.BookingNotFoundException;
import com.alpha.DemoRideWave.ExceptionHandler.CustomerNotFoundException;
import com.alpha.DemoRideWave.ExceptionHandler.DriverNotFoundException;
import com.alpha.DemoRideWave.Ripositories.BookingRepo;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.DriverRepo;
import com.alpha.DemoRideWave.Ripositories.PaymentRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;
@Service
public class CancelBookingService {
	@Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private VehicleRepo vehicleRepo;

    @Autowired
    private PaymentRepo paymentRepo;
    
    @Autowired
    private DriverRepo driverRepo;
    
    @Autowired
    private MailService mailService;

    public ResponceStructure<DriverEn> driverCancelBooking(Integer driverid, Integer bookingid) {

        Booking booking = bookingRepo.findById(bookingid)
                .orElseThrow(() -> new BookingNotFoundException());

        DriverEn driver = driverRepo.findById(driverid)
                .orElseThrow(() -> new DriverNotFoundException());

        LocalDate today = LocalDate.now();
        int cancelCount = 0;

        List<Booking> blist =
                bookingRepo.findByDriverIdAndBookingdate(driverid, today);

        for (Booking b : blist) {
            if ("CANCELLED".equalsIgnoreCase(b.getStatus())
                    || "CANCELD-BY-DRIVER".equalsIgnoreCase(b.getStatus())) {
                cancelCount++;
            }
        }

        // Update booking status
        booking.setStatus("CANCELD-BY-DRIVER");
        booking.setBookingdate(today);

        // Block driver if limit exceeded
        if (cancelCount >= 4) {
            driver.setStatus("BLOCKED");
        }

        bookingRepo.save(booking);
        driverRepo.save(driver);

        // ✅ Prepare response FIRST
        ResponceStructure<DriverEn> rv = new ResponceStructure<>();
        rv.setStatusCode(HttpStatus.OK.value());
        rv.setMessage("Booking cancelled by driver");
        rv.setData(driver);

        // ✅ Prepare mail content (SIMPLE TEXT)
        String toMail = booking.getCust().getEmail();   // customer mail
        String subject = "Booking Cancelled by Driver";

        String mailBody =
                "Hello " + booking.getCust().getName() + ",\n\n" +
                "We regret to inform you that your booking has been cancelled by the driver.\n\n" +
                "Booking Details:\n" +
                "Source Location: " + booking.getSourcelocation() + "\n" +
                "Destination Location: " + booking.getDestinationlocation() + "\n" +
                "Booking Date: " + booking.getBookingdate() + "\n\n" +
                "Please try booking another vehicle.\n\n" +
                "Regards,\nDemoRideWave Team";

        // ✅ Send mail safely (WILL NOT STOP RESPONSE)
        try {
            mailService.seeMail(toMail, subject, mailBody);
        } catch (Exception e) {
            System.out.println("Cancel booking mail failed: " + e.getMessage());
        }

        // ✅ Response ALWAYS returns
        return rv;
    }

//-----------------------------------------CustomerCancelBooking--------------------------------------------------------------

    public ResponceStructure<Customer> customerCancelBooking(Integer customerid, Integer bookingid) {

        // Step 1: Find customer
        Customer customer = customerRepo.findById(customerid)
                .orElseThrow(() -> new CustomerNotFoundException());

        // Increase penalty count
        customer.setPenaltyCount(customer.getPenaltyCount() + 1);

        // Step 2: Find booking
        Booking booking = bookingRepo.findById(bookingid)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Get driver from booking
        DriverEn driver = booking.getDriver();

        // Update booking status
        booking.setStatus("CANCELD-BY-CUSTOMER");

        // Save changes
        customerRepo.save(customer);
        bookingRepo.save(booking);

        // ✅ Prepare response FIRST
        ResponceStructure<Customer> rv = new ResponceStructure<>();
        rv.setStatusCode(HttpStatus.OK.value());
        rv.setMessage("Booking cancelled by customer");
        rv.setData(customer);

        // ✅ Prepare mail content (SEND TO DRIVER)
        String toMail = driver.getMailid();   // driver's email
        String subject = "Booking Cancelled by Customer";

        String mailBody =
                "Hello " + driver.getName() + ",\n\n" +
                "The customer has cancelled the booking.\n\n" +
                "Booking Details:\n" +
                "Source Location: " + booking.getSourcelocation() + "\n" +
                "Destination Location: " + booking.getDestinationlocation() + "\n" +
                "Booking Date: " + booking.getBookingdate() + "\n\n" +
                "Please wait for a new booking.\n\n" +
                "Regards,\nDemoRideWave Team";

        // ✅ Send mail safely (WILL NOT STOP RESPONSE)
        try {
            mailService.seeMail(toMail, subject, mailBody);
        } catch (Exception e) {
            System.out.println("Customer cancel booking mail to driver failed: " + e.getMessage());
        }

        // ✅ Response ALWAYS returns
        return rv;
    }

}
