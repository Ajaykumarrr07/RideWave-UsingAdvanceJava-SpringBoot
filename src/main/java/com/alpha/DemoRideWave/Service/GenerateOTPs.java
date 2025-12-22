package com.alpha.DemoRideWave.Service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.ExceptionHandler.BookingNotFoundException;
import com.alpha.DemoRideWave.ExceptionHandler.ResourceNotFoundException;
import com.alpha.DemoRideWave.Ripositories.BookingRepo;

@Service
public class GenerateOTPs {

    @Autowired
    private BookingRepo bookingRepo;

    // 🔐 Utility method
    private int generate4DigitOtp() {
        return 1000 + new Random().nextInt(9000);
    }

    // ================= PICKUP OTP =================
    public ResponseEntity<ResponceStructure<Booking>>generatePickupOtp(Integer bookingId) {

        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() ->new BookingNotFoundException());

        int otp = generate4DigitOtp();

        booking.setPickupOtp(otp);
        booking.setPickupVerified(false);
        booking.setPickupOtpExpiry(LocalDateTime.now().plusMinutes(2));

        bookingRepo.save(booking);

        ResponceStructure<Booking> rs = new ResponceStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Pickup OTP generated successfully");
        rs.setData(booking);

        return new ResponseEntity<>(rs, HttpStatus.CREATED);
    }

    // ================= VERIFY PICKUP OTP =================
    public ResponseEntity<ResponceStructure<String>>  verifyPickupOtp(Integer bookingId, Integer otp) {

        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (booking.getPickupVerified()) {
            throw new ResourceNotFoundException("Pickup already verified");
        }

        if (LocalDateTime.now().isAfter(booking.getPickupOtpExpiry())) {
            throw new ResourceNotFoundException("Pickup OTP expired");
        }

        if (!booking.getPickupOtp().equals(otp)) {
            throw new ResourceNotFoundException("Invalid Pickup OTP");
        }

        booking.setPickupVerified(true);
        bookingRepo.save(booking);

        ResponceStructure<String> rs = new ResponceStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Pickup OTP verified");
        rs.setData("Pickup verified successfully");

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }

    // ================= DROP OTP =================================================
    public ResponseEntity<ResponceStructure<Booking>>generateDropOtp(Integer bookingId) {

        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() ->new ResourceNotFoundException("Booking not found"));

        int otp = generate4DigitOtp();

        booking.setDropOtp(otp);
        booking.setDropVerified(false);
        booking.setDropOtpExpiry(LocalDateTime.now().plusMinutes(2));

        bookingRepo.save(booking);

        ResponceStructure<Booking> rs = new ResponceStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Drop OTP generated successfully");
        rs.setData(booking);

        return new ResponseEntity<>(rs, HttpStatus.CREATED);
    }

    // ================= VERIFY DROP OTP =================
    public ResponseEntity<ResponceStructure<String>>verifyDropOtp(Integer bookingId, Integer otp) {

        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() ->new BookingNotFoundException());

        if (booking.getDropVerified()) {
            throw new ResourceNotFoundException("Drop already verified");
        }

        if (LocalDateTime.now().isAfter(booking.getDropOtpExpiry())) {
            throw new ResourceNotFoundException("Drop OTP expired");
        }

        if (!booking.getDropOtp().equals(otp)) {
            throw new ResourceNotFoundException("Invalid Drop OTP");
        }

        booking.setDropVerified(true);
        booking.setStatus("COMPLETED");
        bookingRepo.save(booking);

        ResponceStructure<String> rs = new ResponceStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Drop OTP verified");
        rs.setData("Ride completed successfully");

        return new ResponseEntity<>(rs, HttpStatus.OK);
    }
}
