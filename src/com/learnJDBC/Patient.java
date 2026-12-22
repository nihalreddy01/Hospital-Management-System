package com.learnJDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Patient {
	
	private Connection connection;
	private Scanner scanner;
	
	public Patient(Connection connection, Scanner scanner)
	{
		this.connection = connection;
		this.scanner = scanner;

	}
	public void addPatient()
	{
		System.out.println("enter patient's name");
		String name = scanner.next();
		
		System.out.println("enter patient's age");
		int age = scanner.nextInt();
		
		System.out.println("enter patient's gender");
		String gender = scanner.next();
	try
	{
		String Query = "insert into patients(name,age,gender) values(?,?,?)";
		PreparedStatement preparedStatement = connection.prepareStatement(Query);
		preparedStatement.setString(1, name);
		preparedStatement.setInt(2, age);
		preparedStatement.setString(3, gender);

		int affectedRows = preparedStatement.executeUpdate();
 
		if(affectedRows>0)
		{
			System.out.println("patient Added Successfully");
		}
		else
		{
			System.out.println("Failed to add patient!!");
		}
	}
	catch(SQLException e)
	{
		System.out.println("In catch");
	}
	}
 public void viewPatients()
 {
	 String query = "select * from patients";
	 try
	 {
		 PreparedStatement preparedStatement = connection.prepareStatement(query);
		 ResultSet resultset = preparedStatement.executeQuery();
		 
		 System.out.println("patients:");
		 System.out.println("+--------+--------------+------+-----+");
		 System.out.println("| patient ID  | Name         | Age | Gender |");
		 System.out.println("+--------+--------------+------+-----+");
		 
		 while(resultset.next())
		 {
			 int id = resultset.getInt("id");
			 String name = resultset.getString("name");
			 int age = resultset.getInt("age");
			 String gender = resultset.getString("gender");
			 
			 System.out.printf("|%-13s|%-21s|%-6s|%-10|\n" ,id,name,age,gender);
			 System.out.println("+--------+--------------+------+-----+");
		 }
	 }
	 catch(SQLException e)
	 {
		 e.printStackTrace();
	 }
 }
public boolean getPatientByID(int id)
{
	String query = "select * from patients where ID =?";
	try
	{
		PreparedStatement preparedStatement = connection.prepareStatement(query);
		preparedStatement.setInt(1,id);
		ResultSet resultset = preparedStatement.executeQuery();
		
		if(resultset.next())
		{
			return true;
		}
		else
		{
			return true;
		}
	}
	catch(SQLException e)
	{
		System.out.println("In catch");
	}
	return false;
}
	}