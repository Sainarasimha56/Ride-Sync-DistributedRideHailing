package com.example.locationService.dto;

public class VehicleOptionsDTO {
	private VehicleType vehicleType;
	private double farePerKm;
	private double totalFare;
	private int estimatedTime;
	public VehicleOptionsDTO(VehicleType vehicleType, double farePerKm, int estimatedTime,double totalFare) {
		super();
		this.vehicleType = vehicleType;
		this.farePerKm = farePerKm;
		this.estimatedTime = estimatedTime;
		this.totalFare=totalFare;
	}
	public double getTotalFare() {
		return totalFare;
	}
	public void setTotalFare(double totalFare) {
		this.totalFare = totalFare;
	}
	public VehicleOptionsDTO() {
		super();
	}
	public VehicleType getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(VehicleType vehicleType) {
		this.vehicleType = vehicleType;
	}
	public double getFarePerKm() {
		return farePerKm;
	}
	public void setFarePerKm(double farePerKm) {
		this.farePerKm = farePerKm;
	}
	public int getEstimatedTime() {
		return estimatedTime;
	}
	public void setEstimatedTime(int estimatedTime) {
		this.estimatedTime = estimatedTime;
	}
	
	
}
