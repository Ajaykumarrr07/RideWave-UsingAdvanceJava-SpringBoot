package com.alpha.DemoRideWave.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.DemoRideWave.ResponceStructure;
import com.alpha.DemoRideWave.DTO.CurrentLocationDTO;
import com.alpha.DemoRideWave.DTO.RegDriverVehicleDTO;
import com.alpha.DemoRideWave.Entities.Customer;
import com.alpha.DemoRideWave.Entities.DriverEn;
import com.alpha.DemoRideWave.Entities.Vehicle;
import com.alpha.DemoRideWave.Ripositories.DriverRepo;
import com.alpha.DemoRideWave.Ripositories.VehicleRepo;
import com.alpha.DemoRideWave.ExceptionHandler.DriverNotFoundException;


@Service
public class DriverService {
	@Autowired
	private DriverRepo driverRepo;
	@Autowired
	private VehicleRepo vr;
	@Autowired
	private MailService mailService;
	
	
	

	public DriverEn saveDriver(DriverEn d) {
		if (d.getVehicle() != null) {
            d.getVehicle().setDriver(d); // Set reverse mapping
        }

        return driverRepo.save(d);  // Cascade will save Vehicle automatically
    }

	public ResponceStructure<DriverEn> findDriver(long mob) {

		DriverEn d=driverRepo.findByMobileNo(mob).orElseThrow(()->new DriverNotFoundException());
		ResponceStructure<DriverEn> rs=new ResponceStructure<DriverEn>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Driver with Mobile Number " + mob + " Found");
		rs.setData(d);
		return rs;
	}

	public ResponceStructure<String> deleteDriver(long mobileno) {
	    DriverEn d = driverRepo.findByMobileNo(mobileno)
	            .orElseThrow(() -> new DriverNotFoundException());

	    driverRepo.delete(d);

	    ResponceStructure<String> responceStructure = new ResponceStructure<>();
	    responceStructure.setStatusCode(200);
	    responceStructure.setMessage("Driver deleted successfully");
	    responceStructure.setData("Deleted Driver Mobile No: " + mobileno);
	    return responceStructure;
	}
	
	
	
	public ResponceStructure<String> registerDriver(RegDriverVehicleDTO dto) {

		DriverEn driver = new DriverEn();
		driver.setLicenceno(dto.getLicNo());
		driver.setUpiid(dto.getUpiid());
		driver.setName(dto.getDname());
		driver.setAge(dto.getAge());
		driver.setMobileNo(dto.getMobNo());
		driver.setGender(dto.getGender());
		driver.setMailid(dto.getMailid());
		driver.setStatus("Available");

		Vehicle veh = new Vehicle();
		veh.setName(dto.getVname());
		veh.setVehicleno(dto.getVehno());
		veh.setVehicletype(dto.getVtype());
		veh.setVehiclemodel(dto.getVmodel());
		veh.setVehiclecapacity(dto.getVcapacity());
		veh.setAvailablestatus("Available");
		veh.setPriceperkm(dto.getPriceperkm());

		driver.setVehicle(veh);
		veh.setDriver(driver);

		driverRepo.save(driver); // cascade saves Vehicle also

		ResponceStructure<String> rs = new ResponceStructure<>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Driver and Vehicle Registered Successfully");
		rs.setData("Saved Mobile No: " + driver.getMobileNo());
		
		String toMail = "gangaprasadadike404gwr@gmail.com"; // or driver.getMailid()
	    String subject = "Driver Registration Successful";
	    String mailBody = "Hello " + driver.getName() + ",\n\n" + "Your driver profile has been registered successfully.\n\n" +"Vehicle: " + veh.getName() + "\n" +
	            "Vehicle No: " + veh.getVehicleno() + "\n\n" +
	            "Thank you for joining DemoRideWave.\n\n" +
	            "Regards,\nDemoRideWave Team";

	    // ✅Send mail safely (WILL NOT STOP RESPONSE)
	    try {
	        mailService.seeMail(toMail, subject, mailBody);
	    } catch (Exception e) {
	        // log only, DO NOT throw
	        System.out.println("Mail sending failed: " + e.getMessage());
	    }
		return rs;
	}

	
	
	
	
	public ResponceStructure<Vehicle> updateCurrentLocation(Long mobileno, CurrentLocationDTO cuulo) {
		// TODO Auto-generated method stub
		DriverEn driver = driverRepo.findByMobileNo(mobileno)
	            .orElseThrow(() -> new DriverNotFoundException());
		Vehicle v=driver.getVehicle();
		v.setLati(cuulo.getLatitude());
		v.setLogi(cuulo.getLongitude());
		Vehicle vl=vr.save(v);
		
		ResponceStructure<Vehicle> rv=new ResponceStructure<Vehicle>();
		rv.setStatusCode(HttpStatus.CREATED.value());
		rv.setMessage(" CUSTOMER WITH MOBNO :"+mobileno+"LOCATION HAS BEEN UPDATED");
		rv.setData(vl);
		return rv;
		
	}

	




		
}
	


	

	
	
	
	
	

