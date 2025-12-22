package com.alpha.DemoRideWave.DTO;

import com.alpha.DemoRideWave.Entities.Booking;

public class ActiveBookingDTO {

	private String cutomername;
	private  Long customermob;
	private Double currentLocation;
	
	private Booking booking;

	public String getCutomername() {
		return cutomername;
	}

	public void setCutomername(String cutomername) {
		this.cutomername = cutomername;
	}

	public Long getCustomermob() {
		return customermob;
	}

	public void setCustomermob(Long customermob) {
		this.customermob = customermob;
	}

	public Double getCurrentLocation() {
		return currentLocation;
	}

	public void setCurrentLocation(Double currentLocation) {
		this.currentLocation = currentLocation;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	public ActiveBookingDTO(String cutomername, Long customermob, Double currentLocation, Booking booking) {
		super();
		this.cutomername = cutomername;
		this.customermob = customermob;
		this.currentLocation = currentLocation;
		this.booking = booking;
	}

	public ActiveBookingDTO() {
		super();
	}

	@Override
	public String toString() {
		return "ActiveBookingDTO [cutomername=" + cutomername + ", customermob=" + customermob + ", currentLocation="
				+ currentLocation + ", booking=" + booking + "]";
	}
	

}
