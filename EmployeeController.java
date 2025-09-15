package com.controller;
import com.services.EmployeesService;
public class EmployeeController {
	
	public static void main(String[] args) throws Exception{
		
		EmployeesService es=new EmployeesService();
		es.insertData();
		es.updateData();
		es.deleteData();
		es.getSingleRecord();
		es.getAllRecord();
	}

}
