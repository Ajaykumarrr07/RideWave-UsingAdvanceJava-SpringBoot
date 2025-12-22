package com.alpha.DemoRideWave.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.PaymentDTO;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.Payment;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.ExceptionHandler.CustomerNotFoundException;
import com.alpha.DemoRideWave.Ripositories.BookingRepo;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;
import com.alpha.DemoRideWave.Ripositories.PaymentRepo;

@Service
public class PayTypeService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private VehicleRepo vehicleRepo;

    @Autowired
    private PaymentRepo paymentRepo;
    
 @Autowired
  private MailService mailService;

    public ResponseEntity<ResponceStructure<PaymentDTO>> customerRidePayByCash(Integer id) {

        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException());

        booking.setStatus("COMPLETED");
        booking.setPaymentStatus("PAID");
        booking.setActivebookingFlag(false);   // 🔥 THIS WAS MISSING


        Customer customer = booking.getCust();
        customer.setActiveBookingFlag(false);

        Vehicle vehicle = booking.getVehicle();
        vehicle.setAvailablestatus("AVAILABLE");

        Payment payment = new Payment();
        payment.setVehicle(vehicle);
        payment.setCustomer(customer);
        payment.setBooking(booking);

        // Convert fare string → double
        payment.setAmount(
                Double.parseDouble(booking.getFare().replaceAll("[^0-9.]", "")));

        // Save updates
        customerRepo.save(customer);
        vehicleRepo.save(vehicle);
        bookingRepo.save(booking);
        paymentRepo.save(payment);

        // Build DTO
        PaymentDTO paymentDTO = new PaymentDTO();
        paymentDTO.setBooking(booking);
        paymentDTO.setCustomer(customer);
        paymentDTO.setPayment(payment);
        paymentDTO.setVehicle(vehicle);

        // Build Response Structure
        ResponceStructure<PaymentDTO> rv = new ResponceStructure<>();
        rv.setStatusCode(HttpStatus.CREATED.value());
        rv.setMessage("PAYMENT DONE");
        rv.setData(paymentDTO);

        // Return ResponseEntity
        return new ResponseEntity<>(rv, HttpStatus.CREATED);
    }

	
}
