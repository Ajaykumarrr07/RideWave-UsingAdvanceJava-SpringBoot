package com.alpha.DemoRideWave.DTO;

import com.alpha.DemoRideWave.Entities.Booking;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.Payment;
import com.alpha.DemoRideWave.Entities.Vehicle;

public class PaymentDTO {

	private Customer customer;
	private Vehicle vehicle;
	private Booking booking;
	private Payment payment;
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
	public Booking getBooking() {
		return booking;
	}
	public void setBooking(Booking booking) {
		this.booking = booking;
	}
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	public PaymentDTO(Customer customer, Vehicle vehicle, Booking booking, Payment payment) {
		super();
		this.customer = customer;
		this.vehicle = vehicle;
		this.booking = booking;
		this.payment = payment;
	}
	public PaymentDTO() {
		super();
	}
	@Override
	public String toString() {
		return "PaymentDTO [customer=" + customer + ", vehicle=" + vehicle + ", booking=" + booking + ", payment="
				+ payment + "]";
	}
	
	
	
}
