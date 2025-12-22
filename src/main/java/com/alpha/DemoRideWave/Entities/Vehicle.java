package com.alpha.DemoRideWave.Entities;

import java.util.Collection;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Vehicle {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String vehicleno;
	private String vehicletype;
	private String vehiclemodel;
	private Integer vehiclecapacity;
	private String currentcity;
	private String availablestatus;
	private Integer priceperkm;
	private Double lati;
	private Double logi;
	
	@OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
	@JsonManagedReference("vehicle-booking")
	private List<Booking> bookingList;

	@OneToOne
	@JoinColumn(name = "driver_id")
	@JsonBackReference("driver-vehicle")
	private DriverEn driver;
//----------->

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

	public String getVehicleno() {
		return vehicleno;
	}

	public void setVehicleno(String vehicleno) {
		this.vehicleno = vehicleno;
	}

	public String getVehicletype() {
		return vehicletype;
	}

	public void setVehicletype(String vehicletype) {
		this.vehicletype = vehicletype;
	}

	public String getVehiclemodel() {
		return vehiclemodel;
	}

	public void setVehiclemodel(String vehiclemodel) {
		this.vehiclemodel = vehiclemodel;
	}

	public Integer getVehiclecapacity() {
		return vehiclecapacity;
	}

	public void setVehiclecapacity(Integer vehiclecapacity) {
		this.vehiclecapacity = vehiclecapacity;
	}

	public String getCurrentcity() {
		return currentcity;
	}

	public void setCurrentcity(String currentcity) {
		this.currentcity = currentcity;
	}

	public String getAvailablestatus() {
		return availablestatus;
	}

	public void setAvailablestatus(String availablestatus) {
		this.availablestatus = availablestatus;
	}

	public Integer getPriceperkm() {
		return priceperkm;
	}

	public void setPriceperkm(Integer priceperkm) {
		this.priceperkm = priceperkm;
	}

	public Double getLati() {
		return lati;
	}

	public void setLati(Double lati) {
		this.lati = lati;
	}

	public Double getLogi() {
		return logi;
	}

	public void setLogi(Double logi) {
		this.logi = logi;
	}

	public List<Booking> getBookingList() {
		return bookingList;
	}

	public void setBookingList(List<Booking> bookingList) {
		this.bookingList = bookingList;
	}

	public DriverEn getDriver() {
		return driver;
	}

	public void setDriver(DriverEn driver) {
		this.driver = driver;
	}

	@Override
	public String toString() {
		return "Vehicle [id=" + id + ", name=" + name + ", vehicleno=" + vehicleno + ", vehicletype=" + vehicletype
				+ ", vehiclemodel=" + vehiclemodel + ", vehiclecapacity=" + vehiclecapacity + ", currentcity="
				+ currentcity + ", availablestatus=" + availablestatus + ", priceperkm=" + priceperkm + ", lati=" + lati
				+ ", logi=" + logi + ", bookingList=" + bookingList + ", driver=" + driver + "]";
	}

	public Vehicle(String name, String vehicleno, String vehicletype, String vehiclemodel, Integer vehiclecapacity,
			String currentcity, String availablestatus, Integer priceperkm, Double lati, Double logi,
			List<Booking> bookingList, DriverEn driver) {
		super();
		this.name = name;
		this.vehicleno = vehicleno;
		this.vehicletype = vehicletype;
		this.vehiclemodel = vehiclemodel;
		this.vehiclecapacity = vehiclecapacity;
		this.currentcity = currentcity;
		this.availablestatus = availablestatus;
		this.priceperkm = priceperkm;
		this.lati = lati;
		this.logi = logi;
		this.bookingList = bookingList;
		this.driver = driver;
	}

	public Vehicle() {
		super();
	}

	
	
	
	
	

	
	 

	
	
}