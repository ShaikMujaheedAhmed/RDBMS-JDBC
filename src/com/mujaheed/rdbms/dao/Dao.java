package com.mujaheed.rdbms.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.mujaheed.rdbms.entity.Passport;
import com.mujaheed.rdbms.entity.Person;

public class Dao {
	
	public void insertPersonAndPassport(Person person,Passport passport) {
		
		
		
		DatabaseManagement.loadDriver();
		Connection connection = DatabaseManagement.createConnection();
		Statement statement = DatabaseManagement.createStatement(connection);
		
		String sql = "INSERT INTO person VALUES(";
		sql += person.getPersonId()+",";
		sql += "'"+person.getFirstName()+"',";
		sql += "'"+person.getLastName()+"',";
		sql += "'"+person.getGender()+"',";
		sql += "'"+person.getDob()+"',";
		sql += "'"+person.getBirthCity()+"',";
		sql += "'"+person.getFatherName()+"',";
		sql += "'"+person.getMotherName()+"',";
		sql += "'"+person.getSpouseName()+"'";
		sql += ");";
		
		int noOfRowsEffected = DatabaseManagement.executeDml(statement, sql);
		
		if(noOfRowsEffected != 0) {
				System.out.println("record of person inserted successfully");
				
				sql = "INSERT INTO passport VALUES(";
				sql += passport.getPassportId()+",";
				sql += "'"+passport.getPassportNumber()+"',";
				sql += "'"+passport.getPassportType()+"',";
				sql += "'"+passport.getDateOfIssue()+"',";
				sql += "'"+passport.getDateOfExpiry()+"',";
				sql += "'"+passport.getCityOfIssue()+"',";
				sql += "'"+passport.getStateOfIssue()+"',";
				sql += passport.getPersonId()+");";
				
				noOfRowsEffected = DatabaseManagement.executeDml(statement, sql);
				if(noOfRowsEffected != 0) {
					System.out.println("record of passport inserted successfully");
				}
				
		}
		
		
		
	}
	
	public boolean saveRecord() {
		boolean isSaved = false;
		DatabaseManagement.loadDriver();
		Connection connection = DatabaseManagement.createConnection();
		Statement statement = DatabaseManagement.createStatement(connection);
		
		String sql = "SELECT * FROM person;";
		ResultSet resultSet = DatabaseManagement.createresultSet(statement, sql);
		
		
		try {
			ArrayList listEntries = new ArrayList();
			while(resultSet.next()) {
				Person person = new Person();
				person.setPersonId(resultSet.getInt("person_id"));
				person.setFirstName(resultSet.getString("first_name"));
				person.setLastName(resultSet.getString("last_name"));
				person.setGender(resultSet.getString("gender"));
				person.setDob(resultSet.getString("date_of_birth"));
				person.setBirthCity(resultSet.getString("city_of_birth"));
				person.setFatherName(resultSet.getString("father_name"));
				person.setMotherName(resultSet.getString("mother_name"));
				person.setSpouseName(resultSet.getString("spouse_name"));
				
				listEntries.add(person);
				
			}
			for(Object data : listEntries) {
				System.out.println(data);
			}
			
			System.out.println("person records saved successfully");
			isSaved = true;
			
			if(isSaved == true) {
				ArrayList passportList = new ArrayList<>();
				sql = "SELECT * FROM passport;";
				resultSet = DatabaseManagement.createresultSet(statement, sql);
				
				while(resultSet.next()) {
					Passport passport = new Passport();
					passport.setPassportId(resultSet.getInt("passport_id"));
					passport.setPassportNumber(resultSet.getString("passport_number"));
					passport.setPassportType(resultSet.getString("passport_Type"));
					passport.setDateOfIssue(resultSet.getString("date_of_issue"));
					passport.setDateOfExpiry(resultSet.getString("date_of_expiry"));
					passport.setCityOfIssue(resultSet.getString("city_of_issue"));
					passport.setStateOfIssue(resultSet.getString("state_of_issue"));
					passport.setPersonId(resultSet.getInt("person_id"));
					
					passportList.add(passport);					
					
				}
				for(Object data : passportList) {
					System.out.println(data);
				}
				
				System.out.println("passport record saved successfully");
						
			}
		}catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		return isSaved;
		
	}
	
	
}
