package com.alpha.DemoRideWave.DTO;

import java.util.List;

public class BookingHistoryDTO {

    private List<RideDetailDTO> history;
    private Double totalAmount;
	public List<RideDetailDTO> getHistory() {
		return history;
	}
	public void setHistory(List<RideDetailDTO> history) {
		this.history = history;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public BookingHistoryDTO(List<RideDetailDTO> history, Double totalAmount) {
		super();
		this.history = history;
		this.totalAmount = totalAmount;
	}
	public BookingHistoryDTO() {
		super();
	}
	@Override
	public String toString() {
		return "BookingHistoryDTO [history=" + history + ", totalAmount=" + totalAmount + "]";
	}
    
}