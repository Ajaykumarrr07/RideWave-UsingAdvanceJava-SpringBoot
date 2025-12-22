package com.alpha.DemoRideWave.DTO;

public class RideDetailDTO {

    private String source;
    private String destination;
    private String distance;
    private double fare;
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
	public String getDistance() {
		return distance;
	}
	public void setDistance(String distance) {
		this.distance = distance;
	}
	public double getFare() {
		return fare;
	}
	public void setFare(double fare) {
		this.fare = fare;
	}
	public RideDetailDTO(String source, String destination, String distance, double fare) {
		super();
		this.source = source;
		this.destination = destination;
		this.distance = distance;
		this.fare = fare;
	}
	public RideDetailDTO() {
		super();
	}
	@Override
	public String toString() {
		return "RideDetailDTO [source=" + source + ", destination=" + destination + ", distance=" + distance + ", fare="
				+ fare + "]";
	}

}