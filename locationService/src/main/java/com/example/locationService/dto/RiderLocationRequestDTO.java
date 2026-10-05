package com.example.locationService.dto;

public class RiderLocationRequestDTO {
	private int riderID;
	private double latitude;
	private double longitude;
	private String vehicleType;
	public int getRiderID() {
		return riderID;
	}
	public void setRiderID(int riderID) {
		this.riderID = riderID;
	}
	public double getLatitude() {
		return latitude;
	}
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
	public double getLongitude() {
		return longitude;
	}
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public RiderLocationRequestDTO() {
		super();
	}
	public RiderLocationRequestDTO(int riderID, double latitude, double longitude, String vehicleType) {
		super();
		this.riderID = riderID;
		this.latitude = latitude;
		this.longitude = longitude;
		this.vehicleType = vehicleType;
	}
}
