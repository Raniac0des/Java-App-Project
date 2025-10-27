
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataBaseHelper {
	

	//Connect to our database. 
	public Connection getConnection() {
			try {
				String path = System.getProperty("user.dir") + "/medical.db";
				String url = "jdbc:sqlite:" + path;
				return DriverManager.getConnection(url);
			} catch (SQLException e) {
				System.out.println("Error. Please try again"); }
			return null;
				
	}
	
	//Here we are inserting a new patient into the database.
	public void insertPatient(Patient patient) { 
		String sql = ("INSERT INTO patients(id, name, age, allergies, medications, conditions) VALUES(?, ?, ?, ?, ?, ?)") ; 
		Connection connect = getConnection();
		try { 
		PreparedStatement statement = connect.prepareStatement(sql); 
		statement.setString(1, patient.getId());
		statement.setString(2, patient.getName()); 
		statement.setInt(3, patient.getAge()); 
		statement.setString(4, patient.getAllergies()); 
		statement.setString(5, patient.getMedications());
		statement.setString(6, patient.getConditions());
		statement.executeUpdate(); 
		statement.close(); 
		connect.close();
		System.out.println("Patient information is now successfully added!"); 
		
	
		
		}catch(SQLException e) { 
			System.out.println("Error inserting patient  " + e.getMessage());
		}	
	} 
	
	// Use PreparedStatement, get ResultSet, return a Patient object
	//We are going to retrieve a patient object from the database by ID
	public Patient getPatientByID(String id) throws SQLException { 
		String sql =("SELECT * FROM patients WHERE id = ?");  
		try { 
			Connection connect2 = getConnection(); 
			PreparedStatement statement2 = connect2.prepareStatement(sql);
			statement2.setString(1,id); 
			ResultSet results = statement2.executeQuery(); 

		if(results.next()) {
			String name = results.getString("Name"); 
			int age = results.getInt("Age"); 
			String allergies = results.getString("Allergies"); 
			String medications = results.getString("Medications"); 
			String conditions = results.getString("Medical conditions "); 
			
			return new Patient (id, name,age, allergies, medications, conditions) ; 
		}else { 
			System.out.println("No patient was found with ID: " + id + ". Please try again.");
			return null; 
		}
		
		}catch( SQLException e) { 
			System.out.println("Error retrieving message" + e.getMessage()); 		}
		return null;
		
		
	} 
	
	//Here we will  allow a patient to update a specific field based on their ID number they inserted.
	public void updatePatientField(int id,String field, String newValue) { 
		if (!field.equals("name") && !field.equals("age") &&
		        !field.equals("allergies") && !field.equals("medications") &&
		        !field.equals("conditions")) {
		        System.out.println("Invalid field name.");
		        return; } 
		
		
		
		
		
		//Building our SQL query 
		String sql = "UPDATE patients SET " + field + " = ? WHERE id = ?"; 
		try { 
			Connection connect3 = getConnection(); 
			PreparedStatement statement3 = connect3.prepareStatement(sql);
			statement3.setString(1,newValue ); 
			statement3.setInt(2, id); 
			statement3.executeUpdate(); 
			statement3.close(); 
			connect3.close(); 	
			
			
		}catch(SQLException e) { 
			System.out.println("Error retreiving info: " + e.getMessage()); 
					
		}
	}
	//We clear all patient records on the db with this method, (can show in medicalinfo app)
	public void clearAllPatients() {
	    String sql = "DELETE FROM patients";
	    try (Connection connect = getConnection();
	         PreparedStatement statement = connect.prepareStatement(sql)) {
	        statement.executeUpdate();
	        System.out.println("All patient records deleted.");
	    } catch (SQLException e) {
	        System.out.println("Error clearing patients: " + e.getMessage());
	    }
	}
	
	//Finally, here is the logic for checking if a patient exists. 
	public boolean doesPatientExist(String id) {
	    try (Connection connect = getConnection();
	         PreparedStatement statement = connect.prepareStatement("SELECT id FROM patients WHERE id = ?")) {
	        statement.setString(1, id);
	        ResultSet result = statement.executeQuery();
	        return result.next(); 
	    } catch (Exception e) {
	        return false;
	    }
	}
	
} 




