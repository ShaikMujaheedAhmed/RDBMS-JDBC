package com.mujaheed.rdbms.program;

import java.util.Scanner;

import com.mujaheed.rdbms.dao.Dao;
import com.mujaheed.rdbms.entity.Passport;
import com.mujaheed.rdbms.entity.Person;

public class MainProgram1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter person ID : ");
		int input1 = sc.nextInt();
		sc.nextLine();
				
		System.out.print("Enter person First Name : ");
		String input2 = sc.nextLine();
		System.out.print("Enter person Last Name : ");
		String input3 = sc.nextLine();
		System.out.print("Enter person Gender : ");
		String input4 = sc.nextLine();
		System.out.print("Enter person DOB : ");
		String input5 = sc.nextLine();
		System.out.print("Enter person Birth City : ");
		String input6 = sc.nextLine();
		System.out.print("Enter person Father Name : ");
		String input7 = sc.nextLine();
		System.out.print("Enter person Mother Name : ");
		String input8 = sc.nextLine();
		System.out.print("Enter person Spouse Name : ");
		String input9 = sc.nextLine();
		
		System.out.print("Enter passport ID : ");
		int input10 = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter passport Number : ");
		String input11 = sc.nextLine();
		System.out.print("Enter passport Type : ");
		String input12 = sc.nextLine();
		System.out.print("Enter passport Issue date : ");
		String input13 = sc.nextLine();
		System.out.print("Enter passport Expiry Date : ");
		String input14 = sc.nextLine();
		System.out.print("Enter passport Issued City : ");
		String input15 = sc.nextLine();
		System.out.print("Enter passport Issued State : ");
		String input16 = sc.nextLine();
		
		
		
		Person person = new Person(input1,input2,input3,input4,input5,input6,input7,input8,input9);
		Passport passport = new Passport(input10,input11,input12,input13,input14,input15,input16,input1);
		//Person person = new Person();
		
		Dao dao = new Dao();
		dao.insertPersonAndPassport(person, passport);
		dao.saveRecord();
		

	}

}
