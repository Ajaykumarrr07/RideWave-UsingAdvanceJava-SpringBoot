package com.alpha.DemoRideWave.DTO;


public class VehicleDTO {
    private String model;
    private String vehicleNumber;
    private Double pricePerKm;
    private Double averageSpeed;
    private Double estimatedFare;
    private Double estimatedTime;
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public Double getPricePerKm() {
		return pricePerKm;
	}
	public void setPricePerKm(Double pricePerKm) {
		this.pricePerKm = pricePerKm;
	}
	public Double getAverageSpeed() {
		return averageSpeed;
	}
	public void setAverageSpeed(Double averageSpeed) {
		this.averageSpeed = averageSpeed;
	}
	public Double getEstimatedFare() {
		return estimatedFare;
	}
	public void setEstimatedFare(Double estimatedFare) {
		this.estimatedFare = estimatedFare;
	}
	public Double getEstimatedTime() {
		return estimatedTime;
	}
	public void setEstimatedTime(Double estimatedTime) {
		this.estimatedTime = estimatedTime;
	}
	public VehicleDTO(String model, String vehicleNumber, Double pricePerKm, Double averageSpeed, Double estimatedFare,
			Double estimatedTime) {
		super();
		this.model = model;
		this.vehicleNumber = vehicleNumber;
		this.pricePerKm = pricePerKm;
		this.averageSpeed = averageSpeed;
		this.estimatedFare = estimatedFare;
		this.estimatedTime = estimatedTime;
	}
	public VehicleDTO() {
		super();
	}
	@Override
	public String toString() {
		return "VehicleDTO [model=" + model + ", vehicleNumber=" + vehicleNumber + ", pricePerKm=" + pricePerKm
				+ ", averageSpeed=" + averageSpeed + ", estimatedFare=" + estimatedFare + ", estimatedTime="
				+ estimatedTime + "]";
	}

  
}
