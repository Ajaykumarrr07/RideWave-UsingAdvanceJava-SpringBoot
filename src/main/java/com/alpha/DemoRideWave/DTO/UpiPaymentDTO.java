package com.alpha.DemoRideWave.DTO;

import java.util.Arrays;

public class UpiPaymentDTO {

	private Double fare;
	private Byte[] qr;
	public Double getFare() {
		return fare;
	}
	public void setFare(Double fare) {
		this.fare = fare;
	}
	public Byte[] getQr() {
		return qr;
	}
	public void setQr(Byte[] qr) {
		this.qr = qr;
	}
	public UpiPaymentDTO(Double fare, Byte[] qr) {
		super();
		this.fare = fare;
		this.qr = qr;
	}
	public UpiPaymentDTO() {
		super();
	}
	@Override
	public String toString() {
		return "UpiPaymentDTO [fare=" + fare + ", qr=" + Arrays.toString(qr) + "]";
	}
	
}
