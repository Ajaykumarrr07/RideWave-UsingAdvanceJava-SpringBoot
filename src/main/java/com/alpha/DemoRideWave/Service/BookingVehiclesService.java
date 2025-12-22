package com.alpha.DemoRideWave.Service;

import java.time.LocalDate;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.BookingDTO;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.DriverEn;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.ExceptionHandler.CustomerNotFoundException;
import com.alpha.DemoRideWave.ExceptionHandler.VehicleNotFound;
import com.alpha.DemoRideWave.ExceptionHandler.VehicleNotFoundException;
import com.alpha.DemoRideWave.Ripositories.BookingRepo;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.DriverRepo;
import com.alpha.DemoRideWave.Ripositories.PaymentRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;

@Service
public class BookingVehiclesService {

    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private VehicleRepo vehicleRepo;
    @Autowired
    private DriverRepo driverRepo;
    @Autowired
    private PaymentRepo paymentRepo;
    @Autowired
    private BookingRepo bookingRepo;
    
    @Autowired
    private MailService mailService;

    public ResponceStructure<Booking> bookingVehicles(Long mobileNo, BookingDTO bookingdto) {

        // Step 1: Find the customer
        Customer customer = customerRepo.findByMobileNo(mobileNo)
                .orElseThrow(() -> new CustomerNotFoundException());

        // Step 2: Find the vehicle
        Vehicle vehicle = vehicleRepo.findById(bookingdto.getVehicle().getId())
                .orElseThrow(() -> new VehicleNotFoundException());

        if ("BOOKED".equalsIgnoreCase(vehicle.getAvailablestatus())) {
            throw new VehicleNotFound();
        }

        if (!vehicle.getCurrentcity()
                .equalsIgnoreCase(customer.getCurrentLocation())) {
            throw new VehicleNotFound();
        }

        // Step 3: Get driver
        if (vehicle.getDriver() == null) {
            throw new RuntimeException("No driver assigned to this vehicle");
        }
        DriverEn driver = vehicle.getDriver();

        // Step 4: Create Booking
        Booking booking = new Booking();
        booking.setCust(customer);
        booking.setVehicle(vehicle);
        booking.setDriver(driver);
        booking.setSourcelocation(bookingdto.getSourceLocation());
        booking.setDestinationlocation(bookingdto.getDestinationLocation());
        booking.setFare(String.valueOf(bookingdto.getFare()));
        booking.setEstimationtimerequired(bookingdto.getEstimationTime());
        booking.setDistancetravelled(bookingdto.getDistanceTravelled());
        booking.setBookingdate(LocalDate.now());
        booking.setStatus("ACTIVE");
        booking.setActivebookingFlag(true);

        // Step 5: Update vehicle status
        vehicle.setAvailablestatus("BOOKED");

        // Step 6: Save booking
        bookingRepo.save(booking);

        // Step 7: Link booking to customer
        if (customer.getBookingList() == null) {
            customer.setBookingList(new ArrayList<>());
        }
        customer.getBookingList().add(booking);

        // Step 8: Link booking to vehicle
        if (vehicle.getBookingList() == null) {
            vehicle.setBookingList(new ArrayList<>());
        }
        vehicle.getBookingList().add(booking);

        // Step 9: Save all
        customerRepo.save(customer);
        vehicleRepo.save(vehicle);
        driverRepo.save(driver);

        // ✅ Prepare response FIRST
        ResponceStructure<Booking> rc = new ResponceStructure<>();
        rc.setStatusCode(HttpStatus.OK.value());
        rc.setMessage("Booking created successfully");
        rc.setData(booking);

        // ✅ Prepare mail content (SIMPLE TEXT)
        String toMail = customer.getEmail();
        String subject = "Booking Confirmed - DemoRideWave";

        String mailBody =
                "Hello " + customer.getName() + ",\n\n" +
                "Your booking has been confirmed successfully.\n\n" +
                "Trip Details:\n" +
                "Source Location: " + booking.getSourcelocation() + "\n" +
                "Destination Location: " + booking.getDestinationlocation() + "\n" +
                "Distance: " + booking.getDistancetravelled() + " km\n" +
                "Estimated Time: " + booking.getEstimationtimerequired() + "\n" +
                "Fare: ₹" + booking.getFare() + "\n\n" +
                "Driver Details:\n" +
                "Driver Name: " + driver.getName() + "\n" +
                "Driver Mobile No: " + driver.getMobileNo() + "\n\n" +
                "Have a safe journey!\n\n" +
                "Regards,\nDemoRideWave Team";

        // ✅ Send mail safely (WILL NOT STOP RESPONSE)
        try {
            mailService.seeMail(toMail, subject, mailBody);
        } catch (Exception e) {
            System.out.println("Booking mail sending failed: " + e.getMessage());
        }

        // ✅ Response ALWAYS returns
        return rc;
    }

}
