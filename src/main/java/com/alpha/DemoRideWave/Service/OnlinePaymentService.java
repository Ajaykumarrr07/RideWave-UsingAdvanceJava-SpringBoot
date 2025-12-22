package com.alpha.DemoRideWave.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.PaymentDTO;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.Payment;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.ExceptionHandler.ResourceNotFoundException;
import com.alpha.DemoRideWave.Ripositories.BookingRepo;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.PaymentRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;

@Service
public class OnlinePaymentService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private VehicleRepo vehicleRepo;

    @Autowired
    private PaymentRepo paymentRepo;

    public ResponseEntity<ResponceStructure<PaymentDTO>> payOnlineUsingUPI(Integer bookingId) {

        // 1️⃣ Get Booking
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id " + bookingId));

        // 2️⃣ Generate QR Code (Sir given API)
        String upiId = booking.getDriver().getUpiid(); // stored in booking
        String qrApiUrl =
                "https://api.qrserver.com/v1/create-qr-code/?size=300x300&data=upi://pay?pa="
                        + upiId;

        RestTemplate restTemplate = new RestTemplate();
        byte[] qrImage = restTemplate.getForObject(qrApiUrl, byte[].class);

        // 3️⃣ Update Booking Status
        booking.setStatus("COMPLETED");
        booking.setPaymentStatus("PAID");
        booking.setActivebookingFlag(false);

        // 4️⃣ Update Customer
        Customer customer = booking.getCust();
        customer.setActiveBookingFlag(false);

        // 5️⃣ Update Vehicle
        Vehicle vehicle = booking.getVehicle();
        vehicle.setAvailablestatus("AVAILABLE");

        // 6️⃣ Create Payment Record
        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setCustomer(customer);
        payment.setVehicle(vehicle);
        payment.setAmount(
                Double.parseDouble(
                        booking.getFare().replaceAll("[^0-9.]", "")));

        // 7️⃣ Save All
        customerRepo.save(customer);
        vehicleRepo.save(vehicle);
        bookingRepo.save(booking);
        paymentRepo.save(payment);

        // 8️⃣ Build Response DTO
        PaymentDTO dto = new PaymentDTO();
        dto.setBooking(booking);
        dto.setCustomer(customer);
        dto.setVehicle(vehicle);
        dto.setPayment(payment);
          // QR returned to frontend

        // 9️⃣ Response Structure
        ResponceStructure<PaymentDTO> rs = new ResponceStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("ONLINE PAYMENT SUCCESS");
        rs.setData(dto);

        return new ResponseEntity<>(rs, HttpStatus.CREATED);
    }
}

	

