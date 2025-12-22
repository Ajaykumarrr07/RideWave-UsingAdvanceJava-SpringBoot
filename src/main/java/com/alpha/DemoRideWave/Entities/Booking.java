package com.alpha.DemoRideWave.Entities;



import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;


@Entity
public class Booking {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String sourcelocation;
	private String destinationlocation;
	private String distancetravelled;
	private String fare;
	private String estimationtimerequired;
	private LocalDate bookingdate;
	
	// -------------new
	private String type;
	
	private String paymentStatus;
	
	//-------------new
	private String status;  
	
	private Boolean activebookingFlag;

	//-------------OTP FOR BOOKING-----
	 private Integer pickupOtp;
	  private Integer dropOtp;



	    private Boolean pickupVerified = false;
	    private Boolean dropVerified = false;

	    private LocalDateTime pickupOtpExpiry;
	    private LocalDateTime dropOtpExpiry;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "payment_id")
    private Payment payment;
	@ManyToOne
	@JoinColumn(name="customer_id")
	@JsonBackReference("customer-booking")
	private Customer cust;

	@ManyToOne
	@JoinColumn(name="driver_id")
	@JsonBackReference("driver-booking")
	private DriverEn driver;

	@ManyToOne
	@JoinColumn(name="vehicle_id")
	@JsonBackReference("vehicle-booking")
	private Vehicle vehicle;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSourcelocation() {
		return sourcelocation;
	}

	public void setSourcelocation(String sourcelocation) {
		this.sourcelocation = sourcelocation;
	}

	public String getDestinationlocation() {
		return destinationlocation;
	}

	public void setDestinationlocation(String destinationlocation) {
		this.destinationlocation = destinationlocation;
	}

	public String getDistancetravelled() {
		return distancetravelled;
	}

	public void setDistancetravelled(String distancetravelled) {
		this.distancetravelled = distancetravelled;
	}

	public String getFare() {
		return fare;
	}

	public void setFare(String fare) {
		this.fare = fare;
	}

	public String getEstimationtimerequired() {
		return estimationtimerequired;
	}

	public void setEstimationtimerequired(String estimationtimerequired) {
		this.estimationtimerequired = estimationtimerequired;
	}



	public LocalDate getBookingdate() {
		return bookingdate;
	}

	public void setBookingdate(LocalDate localDateTime) {
		this.bookingdate = localDateTime;
	}
	
	

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Boolean getActivebookingFlag() {
		return activebookingFlag;
	}

	public void setActivebookingFlag(Boolean activebookingFlag) {
		this.activebookingFlag = activebookingFlag;
	}

	public Customer getCust() {
		return cust;
	}

	public void setCust(Customer cust) {
		this.cust = cust;
	}

	public DriverEn getDriver() {
		return driver;
	}

	public void setDriver(DriverEn driver) {
		this.driver = driver;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}
	
//--------------------------------------

	
	
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	
	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	//--------------------------------------



//------------------
	
	public Integer getPickupOtp() {
		return pickupOtp;
	}

	public void setPickupOtp(Integer pickupOtp) {
		this.pickupOtp = pickupOtp;
	}

	public Integer getDropOtp() {
		return dropOtp;
	}

	public void setDropOtp(Integer dropOtp) {
		this.dropOtp = dropOtp;
	}

	
	public Boolean getPickupVerified() {
		return pickupVerified;
	}

	public void setPickupVerified(Boolean pickupVerified) {
		this.pickupVerified = pickupVerified;
	}

	public Boolean getDropVerified() {
		return dropVerified;
	}

	public void setDropVerified(Boolean dropVerified) {
		this.dropVerified = dropVerified;
	}

	public LocalDateTime getPickupOtpExpiry() {
		return pickupOtpExpiry;
	}

	public void setPickupOtpExpiry(LocalDateTime pickupOtpExpiry) {
		this.pickupOtpExpiry = pickupOtpExpiry;
	}

	public LocalDateTime getDropOtpExpiry() {
		return dropOtpExpiry;
	}

	public void setDropOtpExpiry(LocalDateTime dropOtpExpiry) {
		this.dropOtpExpiry = dropOtpExpiry;
	}

	


		
	

	

	public Booking(String sourcelocation, String destinationlocation, String distancetravelled, String fare,
			String estimationtimerequired, String type, String paymentStatus, String status, Boolean activebookingFlag,
			Integer pickupOtp, Integer dropOtp, Boolean pickupVerified, Boolean dropVerified,
			LocalDateTime pickupOtpExpiry, LocalDateTime dropOtpExpiry, Payment payment, Customer cust, DriverEn driver,
			Vehicle vehicle) {
		super();
		this.sourcelocation = sourcelocation;
		this.destinationlocation = destinationlocation;
		this.distancetravelled = distancetravelled;
		this.fare = fare;
		this.estimationtimerequired = estimationtimerequired;
		this.type = type;
		this.paymentStatus = paymentStatus;
		this.status = status;
		this.activebookingFlag = activebookingFlag;
		this.pickupOtp = pickupOtp;
		this.dropOtp = dropOtp;
		this.pickupVerified = pickupVerified;
		this.dropVerified = dropVerified;
		this.pickupOtpExpiry = pickupOtpExpiry;
		this.dropOtpExpiry = dropOtpExpiry;
		this.payment = payment;
		this.cust = cust;
		this.driver = driver;
		this.vehicle = vehicle;
	}

	public Booking() {
		super();
	}

	@Override
	public String toString() {
		return "Booking [id=" + id + ", sourcelocation=" + sourcelocation + ", destinationlocation="
				+ destinationlocation + ", distancetravelled=" + distancetravelled + ", fare=" + fare
				+ ", estimationtimerequired=" + estimationtimerequired + ", bookingdate=" + bookingdate + ", type="
				+ type + ", paymentStatus=" + paymentStatus + ", status=" + status + ", activebookingFlag="
				+ activebookingFlag + ", pickupOtp=" + pickupOtp + ", dropOtp=" + dropOtp + ", pickupVerified="
				+ pickupVerified + ", dropVerified=" + dropVerified + ", pickupOtpExpiry=" + pickupOtpExpiry
				+ ", dropOtpExpiry=" + dropOtpExpiry + ", payment=" + payment + ", cust=" + cust + ", driver=" + driver
				+ ", vehicle=" + vehicle + "]";
	}

	



	
	





	
	
	

}