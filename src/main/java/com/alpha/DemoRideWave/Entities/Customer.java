package com.alpha.DemoRideWave.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private Integer age;
	private String gender;
	private Long mobileNo;
	private String email;
	
	private String currentLocation;
	
	private Boolean activeBookingFlag;
	
	private int penaltyCount;
	
	@OneToMany(mappedBy = "cust", cascade = CascadeType.ALL)
	@JsonManagedReference("customer-booking")
	private List<Booking> bookingList;

//////////////////////////////////////

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vehicle_id")
	private Vehicle vehicle;


public Integer getId() {
	return id;
}

public void setId(Integer id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public Integer getAge() {
	return age;
}

public void setAge(Integer age) {
	this.age = age;
}

public String getGender() {
	return gender;
}

public void setGender(String gender) {
	this.gender = gender;
}

public Long getMobileNo() {
	return mobileNo;
}

public void setMobileNo(Long mobileNo) {
	this.mobileNo = mobileNo;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public String getCurrentLocation() {
	return currentLocation;
}

public void setCurrentLocation(String currentLocation) {
	this.currentLocation = currentLocation;
}

public List<Booking> getBookingList() {
	return bookingList;
}

public void setBookingList(List<Booking> bookingList) {
	this.bookingList = bookingList;
}

public Vehicle getVehicle() {
	return vehicle;
}

public void setVehicle(Vehicle vehicle) {
	this.vehicle = vehicle;
}

//----------------added--------
public Boolean getActiveBookingFlag() {
	return activeBookingFlag;
}

public void setActiveBookingFlag(Boolean activeBookingFlag) {
	this.activeBookingFlag = activeBookingFlag;
}

//-------------------------------------


public int getPenaltyCount() {
	return penaltyCount;
}

public void setPenaltyCount(int penaltyCount) {
	this.penaltyCount = penaltyCount;
}

public Customer(String name, Integer age, String gender, Long mobileNo, String email, String currentLocation,
		Boolean activeBookingFlag, List<Booking> bookingList, Vehicle vehicle) {
	super();
	this.name = name;
	this.age = age;
	this.gender = gender;
	this.mobileNo = mobileNo;
	this.email = email;
	this.currentLocation = currentLocation;
	this.activeBookingFlag = activeBookingFlag;
	this.bookingList = bookingList;
	this.vehicle = vehicle;
}


public Customer() {
	super();
}


@Override
public String toString() {
	return "Customer [id=" + id + ", name=" + name + ", age=" + age + ", gender=" + gender + ", mobileNo=" + mobileNo
			+ ", email=" + email + ", currentLocation=" + currentLocation + ", activeBookingFlag=" + activeBookingFlag
			+ ", bookingList=" + bookingList + ", vehicle=" + vehicle + "]";
}
	
	
	

}
