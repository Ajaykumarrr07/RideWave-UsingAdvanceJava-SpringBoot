package com.alpha.DemoRideWave.Ripositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.DriverEn;
@Repository
public interface BookingRepo extends JpaRepository<Booking, Integer> {
    // Fetch bookings by customer
	List<Booking> findByCustAndActivebookingFlag(Customer cust, Boolean activebookingFlag);

    // Fetch bookings by driver
	List<Booking> findByDriverAndActivebookingFlag(DriverEn driver, Boolean activebookingFlag);
	List<Booking> findByDriverIdAndBookingdate(Integer driverid,LocalDate bookingdate);

}
