package com.orangehrm.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;

import org.apache.commons.collections4.map.HashedMap;
import org.apache.logging.log4j.Logger;

import com.orangehrm.base.Baseclass;

public class DBConnection {

	private static final String DB_URL="jdbc:mysql://http://localhost:8080/orangehrm/orangehrm";
	private static final String DB_USERNAME = "root";
	private static final String DB_PASSWORD = "";
	private static final Logger logger = Baseclass.logger;
	
	public static Connection getDBConnection() {
		try {
			logger.info("Starting DB Connection...");
			Connection conn =  DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);
			logger.info("DB Connection succesful");
			return conn;
		} catch (SQLException e) {
			logger.error("Error while establishing the db connection");
			e.printStackTrace();
			return null;
		}
		
	}
	//get the employee details and store in a map
	public static Map<String,String> getEmployeeDetails(String employee_id){
		String query = "SELECT emp_firstname,emp_lastname,emp_middle_name FROM hs_hr_employee WHERE employee_id = "+employee_id;
		
		Map<String, String> employeeDetails = new HashedMap<>();
		
		try(Connection conn = getDBConnection();
				Statement stmt  = conn.createStatement();
				ResultSet rs =  stmt.executeQuery(query)){
			logger.info("Executing the query:"+query);
			if(rs.next()) {
			String firstName = rs.getString("emp_firstname");
			String middleName = rs.getString("emp_middle_name");
			String lastName = rs.getString("emp_lastname");
				
			//store in map
			employeeDetails.put("firstName", firstName);
			employeeDetails.put("middleName", middleName!=null? middleName:"");
			employeeDetails.put("lastName", lastName);
			
			logger.info("Query executed succesfully");
			logger.info("employee data fetched");
			}
			else {
				logger.error("Employee not found");
				
			}
		}
		catch(Exception e){
			logger.error("Errr while executing query");
			e.printStackTrace();
			
		}
		return employeeDetails;
	}
}
