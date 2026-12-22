package com.learnJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class HospitalManagementSystem
{
	
	public static void main(String[] args)
	{
		String URL = "jdbc:mysql://localhost:3306/hospital";

        //Username and Password while installing SQL
      String Username = "root";
      String Password = "HappyLearning";
      
      Connection connection = null;
      //Statement stmt = null;
      //ResultSet resultset   = null;
      Scanner scanner1 = new Scanner(System.in);
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
		try
		{
			connection = DriverManager.getConnection(URL,Username,Password);
			Patient patient = new Patient(connection, scanner1);
			Doctor doctor = new Doctor(connection);
			while(true)
			{
				System.out.println("Hospital Management System");
				System.out.println("1.add Patient");
				System.out.println("2.view Patients");
				System.out.println("3.view Doctors");
				System.out.println("4.Book Appointment");
				System.out.println("5.exit");
				System.out.println("please enter your choice");
				
				int choice = nextInt();
				switch(choice)
				{
				case 1:
					//add patient
					patient.addPatient();
					System.out.println();
					break;
				case 2:
					//view patient's
					patient.viewPatients();
					System.out.println();
					break;
				case 3:
					//view Doctors
					doctor.viewDoctors();
					System.out.println();
					break;
				case 4:
					//book appointment
					bookAppointment(patient, doctor, connection, scanner1);
					System.out.println();
					break;
				case 5:
					System.out.println("thank you! for using hospital management system");
					return;
				default:
					System.out.println("please enter valid input");
					break;
				}
			}
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	private static int nextInt() {
		// TODO Auto-generated method stub
		return 0;
	}
	public static void bookAppointment(Patient patient,Doctor doctor,Connection connection,Scanner scanner)
	{
		System.out.println("please enter Patient ID");
		int patientID = scanner.nextInt();
		System.out.println("please enter doctor id");
		int doctorID = scanner.nextInt();
		System.out.println("please enter appointment date(YYYY-MM-DD):");
		String appointmentDate =scanner.next();
		if(patient.getPatientByID(patientID) && doctor.getDoctorByID(doctorID))
		{
			if(checkDoctorAvailability(doctorID,appointmentDate,connection))
			{
				String appointmentQuery = "INSERT INTO appointments(patient_id,doctor_id,appointment_date) values(?,?,?)";
				try
				{
					PreparedStatement preparedStatement = connection.prepareStatement (appointmentQuery);
					preparedStatement.setInt(1,patientID);
					preparedStatement.setInt(2,doctorID);
					preparedStatement.setString(3, appointmentDate);
					int rowsAffected = preparedStatement.executeUpdate();
					if(rowsAffected>0)
					{
					System.out.println("Appointment Booked");
					}
					else
					{
					System.out.println("Appointment could not be booked");
					}
				}
				catch(SQLException e)
				{
					e.printStackTrace();
				}
				{
					System.out.println("Doctor not available on this date!!");
				}
			}
			else
			{
				System.out.println("Either doctor or patient doesn't exist!!!");
			}
		}
	}
public static boolean checkDoctorAvailability(int doctorID, String appointmentDate,Connection connection)
{
	//Count(*): getting the rows which matches the particular criteria
	String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id=? AND appointment_date = ?";
	try
	{
		PreparedStatement preparedStatement = connection.prepareStatement(query);
		preparedStatement.setInt(1, doctorID);
		preparedStatement.setString(2, appointmentDate);
		ResultSet resultset = preparedStatement.executeQuery();
	if(resultset.next())
	{
		int count = resultset.getInt(1);
		if(count == 0)
		{
		return true;
		}
		else
		{
			return false;
		}
	}
	
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
	return false;
}
}