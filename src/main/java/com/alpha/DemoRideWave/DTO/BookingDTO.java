package com.alpha.DemoRideWave.DTO;

import java.time.LocalDate;

import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.Payment;
import com.alpha.DemoRideWave.Entities.Vehicle;

public class BookingDTO {

    private Integer id;
    private Customer customer;
    private Vehicle vehicle;
    private String sourceLocation;
    private String destinationLocation;  // fixed typo
   
    private Double fare;
    private String distanceTravelled;
    private String estimationTime;
        
    private String paymentStatus;
    private Payment payment;
    private String bookingStatus;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Vehicle getVehicle() {
		return vehicle;
	}
	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}
	public String getSourceLocation() {
		return sourceLocation;
	}
	public void setSourceLocation(String sourceLocation) {
		this.sourceLocation = sourceLocation;
	}
	public String getDestinationLocation() {
		return destinationLocation;
	}
	public void setDestinationLocation(String destinationLocation) {
		this.destinationLocation = destinationLocation;
	}
	public Double getFare() {
		return fare;
	}
	public void setFare(Double fare) {
		this.fare = fare;
	}
	public String getDistanceTravelled() {
		return distanceTravelled;
	}
	public void setDistanceTravelled(String distanceTravelled) {
		this.distanceTravelled = distanceTravelled;
	}
	public String getEstimationTime() {
		return estimationTime;
	}
	public void setEstimationTime(String estimationTime) {
		this.estimationTime = estimationTime;
	}


	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	public String getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}


	public BookingDTO(Integer id, Customer customer, Vehicle vehicle, String sourceLocation, String destinationLocation,
			Double fare, String distanceTravelled, String estimationTime, String paymentStatus, Payment payment,
			String bookingStatus) {
		super();
		this.id = id;
		this.customer = customer;
		this.vehicle = vehicle;
		this.sourceLocation = sourceLocation;
		this.destinationLocation = destinationLocation;
		this.fare = fare;
		this.distanceTravelled = distanceTravelled;
		this.estimationTime = estimationTime;
		this.paymentStatus = paymentStatus;
		this.payment = payment;
		this.bookingStatus = bookingStatus;
	}
	public BookingDTO() {
		super();
	}

    // Constructors, getters, setters...
    
    
}
