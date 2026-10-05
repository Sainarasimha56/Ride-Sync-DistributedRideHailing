package com.example.locationService.dto;

import java.util.ArrayList;

public class FareEstimationResponseDTO {
	private String pickUpAddress;
	private String dropUpAddress;
	private double distance;
	private double estimatedTime;
	private ArrayList<VehicleOptionsDTO> vehicleOptionsDTO;
	public FareEstimationResponseDTO() {
		super();
	}
	public FareEstimationResponseDTO(String pickUpAddress, String dropUpAddress, double distance, double estimatedTime,
			ArrayList<VehicleOptionsDTO> vehicleOptionsDTO) {
		super();
		this.pickUpAddress = pickUpAddress;
		this.dropUpAddress = dropUpAddress;
		this.distance = distance;
		this.estimatedTime = estimatedTime;
		this.vehicleOptionsDTO = vehicleOptionsDTO;
	}
	public String getPickUpAddress() {
		return pickUpAddress;
	}
	public void setPickUpAddress(String pickUpAddress) {
		this.pickUpAddress = pickUpAddress;
	}
	public String getDropUpAddress() {
		return dropUpAddress;
	}
	public void setDropUpAddress(String dropUpAddress) {
		this.dropUpAddress = dropUpAddress;
	}
	public double getDistance() {
		return distance;
	}
	public void setDistance(double distance) {
		this.distance = distance;
	}
	public double getEstimatedTime() {
		return estimatedTime;
	}
	public void setEstimatedTime(double estimatedTime) {
		this.estimatedTime = estimatedTime;
	}
	public ArrayList<VehicleOptionsDTO> getVehicleOptions() {
		return vehicleOptionsDTO;
	}
	public void setVehicleOptions(ArrayList<VehicleOptionsDTO> vehicleOptionsDTO) {
		this.vehicleOptionsDTO = vehicleOptionsDTO;
	}
	
}
