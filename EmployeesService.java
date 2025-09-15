package com.services;
import com.dao.EmployeeDao;
public class EmployeesService {
	
	EmployeeDao ee=new EmployeeDao();
	
	public void insertData() throws Exception 
	{
		
		ee.insertData();
	}
	
	public void updateData() throws Exception 
	{
		
		ee.updateData();
	}
	
	public void deleteData() throws Exception 
	{
		
		ee.deleteData();
	}
	public void getSingleRecord()throws Exception
	{
		
		ee.getSingleRecord();
		
	}
	public void getAllRecord()throws Exception
	{
		
		ee.getAllRecord();
	}
	
	
	

}
