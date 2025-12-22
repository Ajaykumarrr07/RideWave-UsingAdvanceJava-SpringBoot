package com.alpha.DemoRideWave.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.BookingHistoryDTO;
import com.alpha.DemoRideWave.DTO.PaymentDTO;
import com.alpha.DemoRideWave.DTO.RideDetailDTO;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.DriverEn;
import com.alpha.DemoRideWave.ExceptionHandler.ResourceNotFoundException;
import com.alpha.DemoRideWave.Ripositories.BookingRepo;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.DriverRepo;

@Service
public class BookingHistoryService {

    @Autowired
    private DriverRepo driverRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private BookingRepo bookingRepo;

    // ================= DRIVER HISTORY =================
    public ResponceStructure<BookingHistoryDTO> driverBookingHistory(Long mobileno) {

        DriverEn driver = driverRepo.findByMobileNo(mobileno)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Driver not found with mobile number " + mobileno));

        List<Booking> bList = driver.getBookingList();
        List<RideDetailDTO> completedRides = new ArrayList<>();
        List<RideDetailDTO> activeRides = new ArrayList<>();
        double totalCompletedAmount = 0;

        for (Booking book : bList) {
            RideDetailDTO rideDetailDTO = new RideDetailDTO();
            rideDetailDTO.setSource(book.getSourcelocation());
            rideDetailDTO.setDestination(book.getDestinationlocation());
            rideDetailDTO.setDistance(book.getDistancetravelled());

            double fare = Double.parseDouble(book.getFare().replaceAll("[^0-9.]", ""));
            rideDetailDTO.setFare(fare);

            if (book.getActivebookingFlag()) {
                activeRides.add(rideDetailDTO);
            } else {
                completedRides.add(rideDetailDTO);
                totalCompletedAmount += fare;
            }
        }

        BookingHistoryDTO historyDTO = new BookingHistoryDTO();
        historyDTO.setHistory(completedRides);
      historyDTO.setTotalAmount(totalCompletedAmount);

        
        ResponceStructure<BookingHistoryDTO> response = new ResponceStructure<>();
        response.setStatusCode(200);
        response.setMessage("Driver booking history fetched successfully");
        response.setData(historyDTO);

        return response;
    }



    // ================= CUSTOMER HISTORY =================
    public ResponceStructure<BookingHistoryDTO> customerBookingHistory(Long mobileno) {

        Customer customer = customerRepo.findByMobileNo(mobileno)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with mobile number " + mobileno));

        List<Booking> bList = customer.getBookingList();
        List<RideDetailDTO> completedRides = new ArrayList<>();
        List<RideDetailDTO> activeRides = new ArrayList<>();
        double totalCompletedAmount = 0;

        for (Booking book : bList) {
            RideDetailDTO rideDetailDTO = new RideDetailDTO();
            rideDetailDTO.setSource(book.getSourcelocation());
            rideDetailDTO.setDestination(book.getDestinationlocation());
            rideDetailDTO.setDistance(book.getDistancetravelled());

            double fare = Double.parseDouble(book.getFare().replaceAll("[^0-9.]", ""));
            rideDetailDTO.setFare(fare);

            if (book.getActivebookingFlag()) {
                activeRides.add(rideDetailDTO);
            } else {
                completedRides.add(rideDetailDTO);
                totalCompletedAmount += fare;
            }
        }
        BookingHistoryDTO historyDTO = new BookingHistoryDTO();
        historyDTO.setHistory(completedRides);   
        historyDTO.setTotalAmount(totalCompletedAmount);
       

        // Wrap in ResponceStructure
        ResponceStructure<BookingHistoryDTO> response = new ResponceStructure<>();
        response.setStatusCode(200);
        response.setMessage("Customer booking history fetched successfully");
        response.setData(historyDTO);

        return response;
    }




   
}
