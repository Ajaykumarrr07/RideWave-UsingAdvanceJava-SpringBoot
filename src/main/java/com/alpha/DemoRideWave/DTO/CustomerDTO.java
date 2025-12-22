package com.alpha.DemoRideWave.DTO;

public class CustomerDTO {

    private String name;
    private Long mobno;
    private String currentLocation;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getMobno() {
		return mobno;
	}
	public void setMobno(Long mobno) {
		this.mobno = mobno;
	}
	public String getCurrentLocation() {
		return currentLocation;
	}
	public void setCurrentLocation(String currentLocation) {
		this.currentLocation = currentLocation;
	}
	public CustomerDTO(String name, Long mobno, String currentLocation) {
		super();
		this.name = name;
		this.mobno = mobno;
		this.currentLocation = currentLocation;
	}
	public CustomerDTO() {
		super();
	}
	@Override
	public String toString() {
		return "CustomerDTO [name=" + name + ", mobno=" + mobno + ", currentLocation=" + currentLocation + "]";
	}

   
}
