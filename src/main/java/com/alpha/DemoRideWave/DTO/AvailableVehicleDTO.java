package com.alpha.DemoRideWave.DTO;

import java.util.List;

public class AvailableVehicleDTO {
    private CustomerDTO customer;
    private String source;
    private String destination;
    private Double distance;
    private List<VehicleDTO> vehicles;
	public CustomerDTO getCustomer() {
		return customer;
	}
	public void setCustomer(CustomerDTO customer) {
		this.customer = customer;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public Double getDistance() {
		return distance;
	}
	public void setDistance(Double distance) {
		this.distance = distance;
	}
	public List<VehicleDTO> getVehicles() {
		return vehicles;
	}
	public void setVehicles(List<VehicleDTO> vehicles) {
		this.vehicles = vehicles;
	}
	public AvailableVehicleDTO(CustomerDTO customer, String source, String destination, Double distance,
			List<VehicleDTO> vehicles) {
		super();
		this.customer = customer;
		this.source = source;
		this.destination = destination;
		this.distance = distance;
		this.vehicles = vehicles;
	}
	public AvailableVehicleDTO() {
		super();
	}
	@Override
	public String toString() {
		return "AvailableVehicleDTO [customer=" + customer + ", source=" + source + ", destination=" + destination
				+ ", distance=" + distance + ", vehicles=" + vehicles + "]";
	}

  
}
