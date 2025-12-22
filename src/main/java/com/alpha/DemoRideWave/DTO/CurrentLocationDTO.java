package com.alpha.DemoRideWave.DTO;

public class CurrentLocationDTO {
	 private Double latitude;
	 private Double longitude;
	 public Double getLatitude() {
		 return latitude;
	 }
	 public void setLatitude(Double latitude) {
		 this.latitude = latitude;
	 }
	 public Double getLongitude() {
		 return longitude;
	 }
	 public void setLongitude(Double longitude) {
		 this.longitude = longitude;
	 }
	 public CurrentLocationDTO(Double latitude, Double longitude) {
		super();
		this.latitude = latitude;
		this.longitude = longitude;
	 }
	 public CurrentLocationDTO() {
		super();
	 }
	 @Override
	 public String toString() {
		return "CurrentLocationDTO [latitude=" + latitude + ", longitude=" + longitude + "]";
	 }
	 
	 
	 
}