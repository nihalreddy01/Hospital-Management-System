package com.learnJDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor
{

	private Connection connection;
	public Doctor(Connection connection)
	{
		this.connection = connection;
	}
	public void viewDoctors()
	{
		String query = "select * from doctors";
		try
		{
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			ResultSet resultset = preparedStatement.executeQuery();
			System.out.println("Doctors:");
			System.out.println("+--------+--------------+------+-----+");
			System.out.println("| Doctor ID  | Name         | Specialization|");
			System.out.println("+--------+--------------+------+-----+");
			while(resultset.next())
			{
				int id = resultset.getInt("id");
				String name = resultset.getString("name");
				String Specialization = resultset.getString("Specialization"); 
				System.out.printf("|%-13s|%-21s|%-6s|%-10|\n" ,id,name,Specialization);
				System.out.println("+--------+--------------+------+-----+");
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	public boolean getDoctorByID(int id)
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