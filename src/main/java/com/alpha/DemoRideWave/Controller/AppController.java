package com.alpha.DemoRideWave.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.AvailableVehicleDTO;
import com.alpha.DemoRideWave.DTO.BookingDTO;
import com.alpha.DemoRideWave.DTO.BookingHistoryDTO;
import com.alpha.DemoRideWave.DTO.CurrentLocationDTO;
import com.alpha.DemoRideWave.DTO.PaymentDTO;
import com.alpha.DemoRideWave.DTO.RegDriverVehicleDTO;
import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.DriverEn;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.Service.BookingHistoryService;
import com.alpha.DemoRideWave.Service.BookingVehiclesService;
import com.alpha.DemoRideWave.Service.CancelBookingService;
import com.alpha.DemoRideWave.Service.CustamerService;
import com.alpha.DemoRideWave.Service.CustomerAndVehicleLocation;
import com.alpha.DemoRideWave.Service.DriverService;
import com.alpha.DemoRideWave.Service.GenerateOTPs;
import com.alpha.DemoRideWave.Service.OnlinePaymentService;
import com.alpha.DemoRideWave.Service.PayTypeService;
import com.alpha.DemoRideWave.Service.SeeActiveBookingService;
import com.alpha.DemoRideWave.Service.VehicleAvailabilityService;

@RestController
public class AppController {
    @Autowired
	private DriverService driverService;
    
    @Autowired
    private CustamerService custamerService;
    
    @Autowired
    private VehicleAvailabilityService vehicleAvailabilityService;
    
    @Autowired
    private BookingVehiclesService bookingVehiclesService;
    @Autowired
    private SeeActiveBookingService seeActiveBookingService;
    @Autowired
    private BookingHistoryService bookingHistoryservice;
    
    @Autowired
    private CustomerAndVehicleLocation customerAndVehicleLocation;
    @Autowired
    private PayTypeService payTypeService;
    
    @Autowired
    private OnlinePaymentService  onlinepaymentservice ;
    
    
    @Autowired
   private CancelBookingService cancelBookingService;
    
    @Autowired
    private GenerateOTPs generateOTPs;

    
    //--------------------------------------------------------------------------------------------------------
    
    @PostMapping("/savedDriver")
    public void driverSave(@RequestBody DriverEn driver) {
    	 driverService.saveDriver(driver);
    }
	
    @GetMapping("/finddriver")
    public ResponceStructure<DriverEn> findDriver(@RequestParam long mobileno) {
        return driverService.findDriver(mobileno);
    }
    
    @DeleteMapping("/deletedriver")
    public void deleteDriver(@RequestParam Long mobileno) {
    	driverService.deleteDriver(mobileno);
    }
    
   
    
    
    @PostMapping("/registerdriver")
	public ResponceStructure<String> registerDriver(@RequestBody RegDriverVehicleDTO reegDriverVehicleDTO) {
		return driverService.registerDriver(reegDriverVehicleDTO);
	}
    
    @PutMapping("/updatecurrentVehiclelocation")
    public ResponceStructure<Vehicle> updatecurrentVehiclelocation(@RequestParam Long mobileno, @RequestBody CurrentLocationDTO currentLocationDTOulo) {
    	return driverService.updateCurrentLocation(mobileno,currentLocationDTOulo);
    }
    
    
   //--------------------------------Customer----------------------------------
    
    
    @PostMapping("/savedCustomer")
    public ResponceStructure<Customer> saveCustomer(@RequestBody Customer customer) {
    	return custamerService.saveCustomer(customer);
    }
    
    @GetMapping("/findCustomer")
    public ResponceStructure<Customer> findCustomer(@RequestParam long mobileno) {
        return custamerService.findCustomer(mobileno);
    }
    
    
    @DeleteMapping("/deletecustomer")
    public void deleteCustomer(@RequestParam long mobileno) {
    	 custamerService.deleteCustomer(mobileno);
    }
    
   
    
       
    
    
    // ---------------- GET Available Vehicles ----------------
    @GetMapping("/getAvailableVehicles")
    public ResponseEntity<AvailableVehicleDTO> getAvailableVehicles(
            @RequestParam Long mobileNo,
            @RequestParam String destination) {
        return ResponseEntity.ok(vehicleAvailabilityService.getAvailableVehicles(mobileNo, destination));
    }
    
 // ----------------  Booking  ----------------
    
    @PostMapping("/bookvehicles")
    public ResponceStructure<Booking> bookingVehicles(@RequestParam Long mobileNo,@RequestBody BookingDTO bookingdto ) {
    	return bookingVehiclesService.bookingVehicles(mobileNo,bookingdto);
    	
    }
    
    // ------------------ Active Booking  ----------------
    @GetMapping("/seeActiveBookingService")
    public ResponceStructure<Booking> ActiveBookingService(@RequestParam Long mobile) {
    	return seeActiveBookingService.ActiveBookingService(mobile);
     }
    
    // ------------------ Active Driver  ----------------

    @GetMapping("/seeActiveDriver")
    public ResponceStructure<Booking> seeActiveDriver(@RequestParam Long mobile) {
    	return seeActiveBookingService.seeActiveDriver(mobile);
     }
    
    

    //----------------------History booking for Driver--------------------

    @GetMapping("driverseeallbookinghistory")
    public ResponceStructure<BookingHistoryDTO> driverHistory(@RequestParam Long mobileno) {
        return bookingHistoryservice.driverBookingHistory(mobileno);
    }



    //----------------------History booking for customer--------------------
    @GetMapping("/customerseeallbookinghistory")
    public ResponceStructure<BookingHistoryDTO> customerHistory(@RequestParam Long mobileno) {
        return bookingHistoryservice.customerBookingHistory(mobileno);
    }

    
    //----------------------------------Vehicle Location changing----------------------
    @GetMapping("/vehicleLocationChange")
    public ResponceStructure<Vehicle> vehicleLocationChange(@RequestParam Long mobileno, @RequestBody CurrentLocationDTO currentLocationDTO ) {
        return customerAndVehicleLocation.vehicleLocationChange(mobileno,currentLocationDTO);
    }
    
    //----------------------------------Complete the ride----------------------

    
    
    
    
    
    //--------------------------------Pay by cash   ------------------------
    
    @GetMapping("/cashpayment")
    
    public ResponseEntity<ResponceStructure<PaymentDTO>> customerRidePayByCash(@RequestParam Integer id) {
    	return payTypeService.customerRidePayByCash(id);
    }


    
    //--------------------------------Pay by online   ------------------------

    @PostMapping("/upipayment")
    public ResponseEntity<ResponceStructure<PaymentDTO>>
    payOnlineUsingUPI(@RequestParam Integer bookingId) {

        return onlinepaymentservice.payOnlineUsingUPI(bookingId);
    }
    
    
    //--------------------------------Driver  CancleBooking ------------------------  
   
    
    @PostMapping("/driverCancleBooking")
    public ResponceStructure<DriverEn> driverCancelBooking(@RequestParam Integer driverid,@RequestParam Integer bookingid) {
    	return cancelBookingService.driverCancelBooking(driverid,bookingid);
    }
    //--------------------------------Customer   CancleBooking ------------------------
    @PostMapping("/customerCancelBooking")
    public ResponceStructure<Customer> customerCancelBooking(@RequestParam Integer customerid,@RequestParam Integer bookingid) {
    	return cancelBookingService.customerCancelBooking(customerid,bookingid);
    }
    
    
    
    
    // ================= PICKUP OTP =================

    @PostMapping("/pickupotpgenerate")
    public ResponseEntity<ResponceStructure<Booking>> generatePickupOtp( @RequestParam Integer bookingId) {

        return generateOTPs.generatePickupOtp(bookingId);
    }

    // ================= PICKUP OTP verify =================

    @PostMapping("/pickupotpverify")
    public ResponseEntity<ResponceStructure<String>> verifyPickupOtp(
            @RequestParam Integer bookingId,
            @RequestParam Integer otp) {

        return generateOTPs.verifyPickupOtp(bookingId, otp);
    }
 // ================= DROP OTP =================

    @PostMapping("/dropotpgenerate")
    public ResponseEntity<ResponceStructure<Booking>> generateDropOtp(
            @RequestParam Integer bookingId) {

        return generateOTPs.generateDropOtp(bookingId);
    }
   

    
    
    // ================= DROP OTP verify =================

    @PostMapping("/dropotpverify")
    public ResponseEntity<ResponceStructure<String>> verifyDropOtp(
            @RequestParam Integer bookingId,
            @RequestParam Integer otp) {

        return generateOTPs.verifyDropOtp(bookingId, otp);
    }
    
 
 
    
  
    
    
}
    

