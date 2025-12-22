package com.alpha.DemoRideWave.DTO;

public class RegCustomerDTO {
private String name;
private Integer age;
private String gender;
private Long mobno;
private String email;
private Double longi;
private Double lanti;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Integer getAge() {
	return age;
}
public void setAge(Integer age) {
	this.age = age;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public Long getMobno() {
	return mobno;
}
public void setMobno(Long mobno) {
	this.mobno = mobno;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public Double getLongi() {
	return longi;
}
public void setLongi(Double longi) {
	this.longi = longi;
}
public Double getLanti() {
	return lanti;
}
public void setLanti(Double lanti) {
	this.lanti = lanti;
}
public RegCustomerDTO(String name, Integer age, String gender, Long mobno, String email, Double longi, Double lanti) {
	super();
	this.name = name;
	this.age = age;
	this.gender = gender;
	this.mobno = mobno;
	this.email = email;
	this.longi = longi;
	this.lanti = lanti;
}
public RegCustomerDTO() {
	super();
}
@Override
public String toString() {
	return "RegCustomerDTO [name=" + name + ", age=" + age + ", gender=" + gender + ", mobno=" + mobno + ", email="
			+ email + ", longi=" + longi + ", lanti=" + lanti + "]";
}


}