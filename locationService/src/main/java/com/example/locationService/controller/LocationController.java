package com.example.locationService.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.locationService.dto.FareEstimationRequestDTO;
import com.example.locationService.dto.FareEstimationResponseDTO;
import com.example.locationService.dto.ResponseStructure;
import com.example.locationService.dto.RiderLocationRequestDTO;
import com.example.locationService.dto.SearchDestinationResponseDTO;
import com.example.locationService.service.LocationService;

@RestController
public class LocationController {

	@Autowired
	LocationService locationService;
	
	@GetMapping("/location/findDestinationLocation")
	public ResponseStructure<ArrayList> findDestinationLocation(@RequestParam String skey) {
		return locationService.findDestinationLocationService(skey);
	}
	
	@GetMapping("/location/fare-estimate")
	public ResponseStructure<FareEstimationResponseDTO> fareEstimation(@RequestBody FareEstimationRequestDTO ferdto) {
		return locationService.fareEstimationService(ferdto);
	}
	
	@PostMapping("/location/rider/updatecurrloc")
	public void updateRiderCurrLoc(@RequestBody RiderLocationRequestDTO dto) {
		locationService.updateRiderCuurLoc(dto);
		
	}
}
