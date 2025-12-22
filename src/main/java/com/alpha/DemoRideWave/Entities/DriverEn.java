package com.alpha.DemoRideWave.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class DriverEn {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private  Integer id;
private String licenceno;
private String upiid;
private String name;
private String status;
private Integer age;
private Long mobileNo;
private String gender;
private String mailid;
//-------------------------
private String activestatus;
//-------------------------

private Integer countCancel=0;


@OneToOne(mappedBy = "driver", cascade = CascadeType.ALL)
@JsonManagedReference("driver-vehicle")
private Vehicle vehicle;

@OneToMany(mappedBy = "driver", cascade = CascadeType.ALL)
@JsonManagedReference("driver-booking")
private List<Booking> bookingList;

public Integer getId() {
	return id;
}

public void setId(Integer id) {
	this.id = id;
}

public String getLicenceno() {
	return licenceno;
}

public void setLicenceno(String licenceno) {
	this.licenceno = licenceno;
}

public String getUpiid() {
	return upiid;
}

public void setUpiid(String upiid) {
	this.upiid = upiid;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getStatus() {
	return status;
}

public void setStatus(String status) {
	this.status = status;
}

public Integer getAge() {
	return age;
}

public void setAge(Integer age) {
	this.age = age;
}

public Long getMobileNo() {
	return mobileNo;
}

public void setMobileNo(Long mobileNo) {
	this.mobileNo = mobileNo;
}

public String getGender() {
	return gender;
}

public void setGender(String gender) {
	this.gender = gender;
}

public String getMailid() {
	return mailid;
}

public void setMailid(String mailid) {
	this.mailid = mailid;
}

public String getActivestatus() {
	return activestatus;
}

public void setActivestatus(String activestatus) {
	this.activestatus = activestatus;
}

public Vehicle getVehicle() {
	return vehicle;
}

public void setVehicle(Vehicle vehicle) {
	this.vehicle = vehicle;
}

public List<Booking> getBookingList() {
	return bookingList;
}

public void setBookingList(List<Booking> bookingList) {
	this.bookingList = bookingList;
}




public Integer getCountCancel() {
	return countCancel;
}

public void setCountCancel(Integer countCancel) {
	this.countCancel = countCancel;
}

public DriverEn(String licenceno, String upiid, String name, String status, Integer age, Long mobileNo, String gender,
		String mailid, String activestatus, Vehicle vehicle, List<Booking> bookingList) {
	super();
	this.licenceno = licenceno;
	this.upiid = upiid;
	this.name = name;
	this.status = status;
	this.age = age;
	this.mobileNo = mobileNo;
	this.gender = gender;
	this.mailid = mailid;
	this.activestatus = activestatus;
	this.vehicle = vehicle;
	this.bookingList = bookingList;
}




public DriverEn() {
	super();
}

@Override
public String toString() {
	return "DriverEn [id=" + id + ", licenceno=" + licenceno + ", upiid=" + upiid + ", name=" + name + ", status="
			+ status + ", age=" + age + ", mobileNo=" + mobileNo + ", gender=" + gender + ", mailid=" + mailid
			+ ", activestatus=" + activestatus + ", vehicle=" + vehicle + ", bookingList=" + bookingList + "]";
}



//--->





}