package com.dao;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeDao {
	public void insertData()throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee","root","aditya@436");
		Statement s= c.createStatement();
		int a= s.executeUpdate("insert into employee(id,name,age,department,experience)values(1,'Aditya',22,'Developer',2),(2,'Dhiraj',23,'Developer',3),(3,'Omkar',23,'Testing',1),(4,'Rohit',22,'Developer',1),(5,'Aniket',18,'Testing',0)");
		if(a > 0)
		{
			System.out.println("Data Is Inserted");
		}
		else {
			System.out.println("Data Is Not Inserted");
		}
		c.close();
			
		
	}
	public void updateData()throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee","root","aditya@436");
		Statement s= c.createStatement();
		int b = s.executeUpdate("update employee set department ='Testing'  where id = 2");
		if(b > 0)
		{
			System.out.println("Data Updated sucessfully");
		}
		else {
			System.out.println("Data Is Not updated");
		}
		c.close();
			
		
	}
	public void deleteData()throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee","root","aditya@436");
		Statement s= c.createStatement();
		int d= s.executeUpdate("Delete from employee where  id = 3");
		if(d > 0)
		{
			System.out.println("Data deleted Sucessfully");
		}
		else {
			System.out.println("Data Is Not Deleted");
		}
		c.close();
			
		
	}
	public void getSingleRecord()throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee","root","aditya@436");
		Statement s= c.createStatement();
		ResultSet r=s.executeQuery("Select * from employee where id = 2;");
		if(r.next())
		{
			System.out.println("Date Is Fetched");
		}
		else {
			System.out.println("Data Is Not Fetched");
		}
		s.close();
		
	}
	public void getAllRecord()throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee","root","aditya@436");
		Statement s= c.createStatement();
		ResultSet r=s.executeQuery("Select * from employee;");
		if(r.next())
		{
			System.out.println("All Data Is Fetched");
		}
		else {
			System.out.println("Data Is Not Fetched");
		}
		s.close();
		
	}
	

}
