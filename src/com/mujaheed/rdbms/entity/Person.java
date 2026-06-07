package com.mujaheed.rdbms.entity;

public class Person {
	private int personId;
	private String firstName;
	private String lastName;
	private String gender;
	private String dob;
	private String birthCity;
	private String fatherName;
	private String motherName;
	private String spouseName;
	
	public Person(int personId, String firstName, String lastName, String gender, String dob, String birthCity,
			String fatherName, String motherName, String spouseName) {
		this.personId = personId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.gender = gender;
		this.dob = dob;
		this.birthCity = birthCity;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.spouseName = spouseName;
	}
	
	public Person() {
		
	}
	
	
	public int getPersonId() {
		return personId;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public String getGender() {
		return gender;
	}
	public String getDob() {
		return dob;
	}
	public String getBirthCity() {
		return birthCity;
	}
	public String getFatherName() {
		return fatherName;
	}
	public String getMotherName() {
		return motherName;
	}
	public String getSpouseName() {
		return spouseName;
	}
	public void setPersonId(int personId) {
		this.personId = personId;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public void setBirthCity(String birthCity) {
		this.birthCity = birthCity;
	}
	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}
	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}
	public void setSpouseName(String spouseName) {
		this.spouseName = spouseName;
	}

	@Override
	public String toString() {
		return "Person [personId=" + personId + ", firstName=" + firstName + ", lastName=" + lastName + ", gender="
				+ gender + ", dob=" + dob + ", birthCity=" + birthCity + ", fatherName=" + fatherName + ", motherName="
				+ motherName + ", spouseName=" + spouseName + "]";
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}
	
	
	
}
