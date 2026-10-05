package com.example.locationService.dto;

public class SearchDestinationResponseDTO {
	private String displayName;
	private String city;
	private String pinCode;
	private String subrub;
	private String country;
	private String state;
	private double latitude;
	private double longtitude;

	public SearchDestinationResponseDTO() {
		super();
	}

	public SearchDestinationResponseDTO(String displayName, String city, String pinCode, String subrub, String country,
			String state, double latitude, double longtitude) {
		super();
		this.displayName = displayName;
		this.city = city;
		this.pinCode = pinCode;
		this.subrub = subrub;
		this.country = country;
		this.state = state;
		this.latitude = latitude;
		this.longtitude = longtitude;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public String getSubrub() {
		return subrub;
	}

	public void setSubrub(String subrub) {
		this.subrub = subrub;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongtitude() {
		return longtitude;
	}

	public void setLongtitude(double longtitude) {
		this.longtitude = longtitude;
	}

	@Override
	public String toString() {
		return "SearchDestinationResponseDTO [displayName=" + displayName + ", city=" + city + ", pinCode=" + pinCode
				+ ", subrub=" + subrub + ", country=" + country + ", state=" + state + ", latitude=" + latitude
				+ ", longtitude=" + longtitude + "]";
	}

}