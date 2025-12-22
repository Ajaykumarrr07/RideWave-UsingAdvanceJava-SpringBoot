package com.alpha.DemoRideWave;

public class DistanceResponse {

    private double distance;
    private double time;

    public double getDistance() {
        return distance;
    }
    public void setDistance(double distance) {
        this.distance = distance;
    }
    public double getTime() {
        return time;
    }
    public void setTime(double time) {
        this.time = time;
    }
	@Override
	public String toString() {
		return "DistanceResponse [distance=" + distance + ", time=" + time + "]";
	}
	public DistanceResponse(double distance, double time) {
		super();
		this.distance = distance;
		this.time = time;
	}
	public DistanceResponse() {
		super();
	}
    
}
