package com.alpha.DemoRideWave.DTO;

public class RegDriverVehicleDTO {
private String licNo;
private String upiid;
private String dname;
private Integer age;
private Long mobNo;
private String gender;
private String mailid;

private String vname;
private String vehno;
private String vtype;
private String vmodel;
private Integer vcapacity;
private Double logi;
private Double lati;
private Integer priceperkm;
public String getLicNo() {
	return licNo;
}
public void setLicNo(String licNo) {
	this.licNo = licNo;
}
public String getUpiid() {
	return upiid;
}
public void setUpiid(String upiid) {
	this.upiid = upiid;
}
public String getDname() {
	return dname;
}
public void setDname(String dname) {
	this.dname = dname;
}
public Integer getAge() {
	return age;
}
public void setAge(Integer age) {
	this.age = age;
}
public Long getMobNo() {
	return mobNo;
}
public void setMobNo(Long mobNo) {
	this.mobNo = mobNo;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getMailid() {
	return mailid;
}
public void setMailid(String mailid) {
	this.mailid = mailid;
}
public String getVname() {
	return vname;
}
public void setVname(String vname) {
	this.vname = vname;
}
public String getVehno() {
	return vehno;
}
public void setVehno(String vehno) {
	this.vehno = vehno;
}
public String getVtype() {
	return vtype;
}
public void setVtype(String vtype) {
	this.vtype = vtype;
}
public String getVmodel() {
	return vmodel;
}
public void setVmodel(String vmodel) {
	this.vmodel = vmodel;
}
public Integer getVcapacity() {
	return vcapacity;
}
public void setVcapacity(Integer vcapacity) {
	this.vcapacity = vcapacity;
}
public Double getLogi() {
	return logi;
}
public void setLogi(Double logi) {
	this.logi = logi;
}
public Double getLati() {
	return lati;
}
public void setLati(Double lati) {
	this.lati = lati;
}
public Integer getPriceperkm() {
	return priceperkm;
}
public void setPriceperkm(Integer priceperkm) {
	this.priceperkm = priceperkm;
}
public RegDriverVehicleDTO(String licNo, String upiid, String dname, Integer age, Long mobNo, String gender,
		String mailid, String vname, String vehno, String vtype, String vmodel, Integer vcapacity, Double logi,
		Double lati, Integer priceperkm) {
	super();
	this.licNo = licNo;
	this.upiid = upiid;
	this.dname = dname;
	this.age = age;
	this.mobNo = mobNo;
	this.gender = gender;
	this.mailid = mailid;
	this.vname = vname;
	this.vehno = vehno;
	this.vtype = vtype;
	this.vmodel = vmodel;
	this.vcapacity = vcapacity;
	this.logi = logi;
	this.lati = lati;
	this.priceperkm = priceperkm;
}
public RegDriverVehicleDTO() {
	super();
}

}