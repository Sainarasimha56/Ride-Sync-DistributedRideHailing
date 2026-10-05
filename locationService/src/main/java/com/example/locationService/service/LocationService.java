package com.example.locationService.service;

//import java.awt.List;
import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.locationService.dto.FareEstimationRequestDTO;
//import com.example.locationService.dto.FareEstimationResponse;
import com.example.locationService.dto.FareEstimationResponseDTO;
import com.example.locationService.dto.ResponseStructure;
import com.example.locationService.dto.RiderLocationRequestDTO;
import com.example.locationService.dto.SearchDestinationResponseDTO;
import com.example.locationService.dto.VehicleOptionsDTO;
import com.example.locationService.dto.VehicleType;
import com.example.locationService.exception.LocationNotIndiaException;
import com.example.locationService.exception.UnIdentifiedLocation;

@Service
public class LocationService {

	@Autowired
	private RestTemplate restTemplate;

	public ResponseStructure<ArrayList> findDestinationLocationService(String skey) {

		String url = "https://api.locationiq.com/v1/autocomplete?key=pk.9bf43000e815b82b99fb35b68ac9419f&q=" + skey
				+ "&limit=5&dedupe=1";
		if (skey.length() < 3) {
			throw new UnIdentifiedLocation();
		}

		ArrayList<Map<String, Object>> response = restTemplate.getForObject(url, ArrayList.class);

		ArrayList<SearchDestinationResponseDTO> list = new ArrayList<>();

		for (Map<String, Object> obj : response) {

			SearchDestinationResponseDTO dto = new SearchDestinationResponseDTO();

			Map<String, Object> address = (Map<String, Object>) obj.get("address");

			dto.setDisplayName((String) obj.get("display_name"));
			dto.setLatitude(Double.parseDouble((String) obj.get("lat")));
			dto.setLongtitude(Double.parseDouble((String) obj.get("lon")));

			if (address != null) {
				String country = (String) address.get("country");
				if (country != null && country.equalsIgnoreCase("india")) {
					dto.setCity((String) address.get("city"));
					dto.setSubrub((String) address.get("suburb"));
					dto.setCountry((String) address.get("country"));
					dto.setState((String) address.get("state"));
					dto.setPinCode((String) address.get("postcode"));
					list.add(dto);
				} else {
					throw new LocationNotIndiaException();
				}

			}

		}
		ResponseStructure<ArrayList> res1 = new ResponseStructure<ArrayList>();
		res1.setData(list);
		res1.setStatuscode(HttpStatus.ACCEPTED.value());
		res1.setMessage("Location Found Successfully");
		return res1;
	}

	public ResponseStructure<FareEstimationResponseDTO> fareEstimationService(FareEstimationRequestDTO ferdto) {
		String searchKey = "https://us1.locationiq.com/v1/directions/driving/" + ferdto.getPickUpLongitude() + ","
				+ ferdto.getPickUpLatitude() + ";" + ferdto.getDropUpLongitude() + "," + ferdto.getDropUpLatitude()
				+ "?key=pk.44915515439a33dd61fa367f19196d5f&steps=true&alternatives=true&geometries=polyline&overview=full&";
		Map<String, Object> list = restTemplate.getForObject(searchKey, Map.class);
		ArrayList<Map<String, Object>> routes = (ArrayList<Map<String, Object>>) list.get("routes");

		Map<String, Object> route = routes.get(0);
		double distance = ((Number) route.get("distance")).doubleValue()/1000;
		double duration = ((Number) route.get("duration")).doubleValue()/60;
		distance = Math.round(distance * 100.0) / 100.0;
		
		
		ArrayList<VehicleOptionsDTO> vehicles = new ArrayList<>();
		// Bike
		VehicleOptionsDTO bike = new VehicleOptionsDTO();
		bike.setVehicleType(VehicleType.BIKE);
		bike.setFarePerKm(10);
		bike.setTotalFare(Math.round(distance * 10));
		bike.setEstimatedTime((int) duration);
		vehicles.add(bike);
		// Auto
		VehicleOptionsDTO auto = new VehicleOptionsDTO();
		auto.setVehicleType(VehicleType.AUTO);
		auto.setFarePerKm(20);
		auto.setTotalFare(Math.round(distance * 20));
		auto.setEstimatedTime((int) duration);
		vehicles.add(auto);
		// Car
		VehicleOptionsDTO car = new VehicleOptionsDTO();
		car.setVehicleType(VehicleType.CAB);
		car.setFarePerKm(30);
		car.setTotalFare(Math.round(distance * 30));
		car.setEstimatedTime((int) duration);
		vehicles.add(car);

		
		FareEstimationResponseDTO fsr=new FareEstimationResponseDTO();
		fsr.setPickUpAddress(ferdto.getPickUpAddress());
		fsr.setDropUpAddress(ferdto.getDropAddress());
		fsr.setDistance(distance);
		fsr.setEstimatedTime((int)duration);
		fsr.setVehicleOptions(vehicles);
		
		ResponseStructure<FareEstimationResponseDTO> res=new ResponseStructure<FareEstimationResponseDTO>();
		res.setMessage("Fare estimated successfully.");
		res.setStatuscode(HttpStatus.ACCEPTED.value());
		res.setData(fsr);
		return res;

	}
	
	@Autowired
	RedisTemplate<String, Object> redisTemplate;

	public void updateRiderCuurLoc(RiderLocationRequestDTO dto) {
		String key=dto.getRiderID()+"_"+dto.getVehicleType().toUpperCase();
		Point value=new Point(dto.getLongitude(),dto.getLatitude());
		redisTemplate.opsForGeo().add("RIDERCURRENTLOCATION", value,key);
		
	}
	
}