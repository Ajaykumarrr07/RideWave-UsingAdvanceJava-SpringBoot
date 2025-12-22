package com.alpha.DemoRideWave.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.CurrentLocationDTO;

import com.alpha.DemoRideWave.Entities.DriverEn;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.ExceptionHandler.DriverNotFoundException;
import com.alpha.DemoRideWave.Ripositories.DriverRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;

@Service
public class CustomerAndVehicleLocation {
	@Autowired
	private VehicleRepo vehicleRepoi;
	
	private DriverRepo driverRepo;
	

	public ResponceStructure<Vehicle> vehicleLocationChange(Long mobileno,CurrentLocationDTO currentLocationDTO) {
		
		// TODO Auto-generated method stub
		DriverEn driver = driverRepo.findByMobileNo(mobileno)
	            .orElseThrow(() -> new DriverNotFoundException());
		Vehicle v=driver.getVehicle();
		v.setLati(currentLocationDTO.getLatitude());
		v.setLogi(currentLocationDTO.getLongitude());
		Vehicle vl=vehicleRepoi.save(v);
		
		ResponceStructure<Vehicle> rv=new ResponceStructure<Vehicle>();
		rv.setStatusCode(HttpStatus.CREATED.value());
		rv.setMessage(" CUSTOMER WITH MOBNO :"+mobileno+"LOCATION HAS BEEN UPDATED");
		rv.setData(vl);
		return rv;
		
	}
	}

	
	
	

