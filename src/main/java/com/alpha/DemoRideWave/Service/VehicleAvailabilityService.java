package com.alpha.DemoRideWave.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.alpha.DemoRideWave.DTO.AvailableVehicleDTO;
import com.alpha.DemoRideWave.DTO.CustomerDTO;
import com.alpha.DemoRideWave.DTO.VehicleDTO;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.Ripositories.CustomerRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;

import com.alpha.DemoRideWave.RestTemplateConfig;

@Service
public class VehicleAvailabilityService {
    @Autowired
    private final CustomerRepo custRepo;
    @Autowired
    private final VehicleRepo vehicleRepo;
    @Autowired
    private final RestTemplate restTemplate;

    @Value("${locationiq.api.key}")
    private String locationIqApiKey;

    public VehicleAvailabilityService(CustomerRepo custRepo,
                                      VehicleRepo vehicleRepo,
                                      RestTemplate restTemplate) {
        this.custRepo = custRepo;
        this.vehicleRepo = vehicleRepo;
        this.restTemplate = restTemplate;
    }

    public AvailableVehicleDTO getAvailableVehicles(Long mobileNo, String destinationCity) {

        // Step 1: Fetch customer by mobile number
    	
    	
    	Customer customer = custRepo.findByMobileNo(mobileNo)
    	        .orElseThrow(() -> new RuntimeException("Customer not found"));

        
        

        String source = customer.getCurrentLocation();

        // Step 2: Get coordinates
        double[] sourceCoords = getCoordinates(source);
        double[] destCoords = getCoordinates(destinationCity);

        // Step 3: Distance + Duration
        double[] distanceData = getDistanceAndTime(sourceCoords, destCoords);
        double distanceKm = distanceData[0];
        double durationHr = distanceData[1];

        // Step 4: Fetch all available vehicles in customer city
        List<Vehicle> availableVehicles =
                vehicleRepo.findByAvailablestatusAndCurrentcity("AVAILABLE", customer.getCurrentLocation());

        // Step 5: Prepare vehicle list for response
        List<VehicleDTO> vehicleDTOList = new ArrayList<>();
        double avgSpeed = 50; // km/h

        for (Vehicle v : availableVehicles) {
            VehicleDTO vd = new VehicleDTO();
            vd.setModel(v.getVehiclemodel());
            vd.setVehicleNumber(v.getVehicleno());
            vd.setPricePerKm(v.getPriceperkm().doubleValue());


            vd.setAverageSpeed(avgSpeed);
            vd.setEstimatedFare(v.getPriceperkm() * distanceKm);  // ₹ fare
            vd.setEstimatedTime(distanceKm / avgSpeed);           // hours

            vehicleDTOList.add(vd);
        }

        // Step 6: Prepare customer response
        CustomerDTO custDTO = new CustomerDTO();
       
        custDTO.setName(customer.getName());
        custDTO.setMobno(customer.getMobileNo());
        custDTO.setCurrentLocation(source);

        // Step 7: Prepare final response
        AvailableVehicleDTO dto = new AvailableVehicleDTO();
        dto.setCustomer(custDTO);
        dto.setSource(source);
        dto.setDestination(destinationCity);
        dto.setDistance(distanceKm);
        dto.setVehicles(vehicleDTOList);

        return dto;
    }


    // ==================== LocationIQ API Calls ====================

    private double[] getCoordinates(String location) {

        String url = UriComponentsBuilder
                .fromUriString("https://us1.locationiq.com/v1/search.php")
                .queryParam("key", locationIqApiKey)
                .queryParam("q", location)
                .queryParam("format", "json")
                .toUriString();

        LocationIQResponse[] response =
                restTemplate.getForObject(url, LocationIQResponse[].class);

        if (response == null || response.length == 0)
            throw new RuntimeException("Invalid location: " + location);

        return new double[]{
                Double.parseDouble(response[0].lat),
                Double.parseDouble(response[0].lon)
        };
    }

    private double[] getDistanceAndTime(double[] source, double[] dest) {

        String url = UriComponentsBuilder
                .fromUriString("https://us1.locationiq.com/v1/matrix/driving/")
                .path(source[1] + "," + source[0] + ";" + dest[1] + "," + dest[0])
                .queryParam("key", locationIqApiKey)
                .queryParam("annotations", "distance,duration")
                .toUriString();

        MatrixResponse response =
                restTemplate.getForObject(url, MatrixResponse.class);

        if (response == null || response.distances == null)
            throw new RuntimeException("Distance API failed");

        double distanceKm = response.distances[0][1] / 1000.0;
        double durationHr = response.durations[0][1] / 3600.0;

        return new double[]{distanceKm, durationHr};
    }


    // ==================== Helper Classes ====================

    static class LocationIQResponse {
        public String lat;
        public String lon;
    }

    static class MatrixResponse {
        public double[][] distances;
        public double[][] durations;
    }
}
