package com.example.locationService.dto;

public class FareEstimationRequestDTO {
	private double pickUpLatitude;
	private double pickUpLongitude;
	private double dropUpLatitude;
	private double dropUpLongitude;
	
	private String pickUpAddress;
	private String dropAddress;
	public FareEstimationRequestDTO(double pickUpLatitude, double pickUpLongitude, double dropUpLatitude,
			double dropUpLongitude, String pickUpAddress, String dropAddress) {
		super();
		this.pickUpLatitude = pickUpLatitude;
		this.pickUpLongitude = pickUpLongitude;
		this.dropUpLatitude = dropUpLatitude;
		this.dropUpLongitude = dropUpLongitude;
		this.pickUpAddress = pickUpAddress;
		this.dropAddress = dropAddress;
	}
	public FareEstimationRequestDTO() {
		super();
	}
	public double getPickUpLatitude() {
		return pickUpLatitude;
	}
	public void setPickUpLatitude(double pickUpLatitude) {
		this.pickUpLatitude = pickUpLatitude;
	}
	public double getPickUpLongitude() {
		return pickUpLongitude;
	}
	public void setPickUpLongitude(double pickUpLongitude) {
		this.pickUpLongitude = pickUpLongitude;
	}
	public double getDropUpLatitude() {
		return dropUpLatitude;
	}
	public void setDropUpLatitude(double dropUpLatitude) {
		this.dropUpLatitude = dropUpLatitude;
	}
	public double getDropUpLongitude() {
		return dropUpLongitude;
	}
	public void setDropUpLongitude(double dropUpLongitude) {
		this.dropUpLongitude = dropUpLongitude;
	}
	public String getPickUpAddress() {
		return pickUpAddress;
	}
	public void setPickUpAddress(String pickUpAddress) {
		this.pickUpAddress = pickUpAddress;
	}
	public String getDropAddress() {
		return dropAddress;
	}
	public void setDropAddress(String dropAddress) {
		this.dropAddress = dropAddress;
	}
	
	
	
	
}
