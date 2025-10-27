import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class PatientInventory extends JFrame {
    private JTextArea displayArea;
 
    //Constructor that calls and loads the method.
    public PatientInventory() {
        setTitle("Patient Inventory");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(displayArea));

        loadPatients();
    }
    
    //This method loads patients from the database, and then displays the results in the text box.
    private void loadPatients() {
        StringBuilder string_build = new StringBuilder();
        try (Connection connect = new DataBaseHelper().getConnection();
             PreparedStatement statement = connect.prepareStatement("SELECT * FROM patients");
             ResultSet result = statement.executeQuery()) {
           
            while (result.next()) {
            	string_build.append("ID: ").append(result.getString("id")).append("\n");
            	string_build.append("Name: ").append(result.getString("name")).append("\n");
            	string_build.append("Age: ").append(result.getInt("age")).append("\n");
            	string_build.append("Allergies: ").append(result.getString("allergies")).append("\n");
            	string_build.append("Medications: ").append(result.getString("medications")).append("\n");
            	string_build.append("Conditions: ").append(result.getString("conditions")).append("\n");
            	string_build.append("------------------------------\n");
            }
        } catch (SQLException e) {
        	string_build.append("Error loading patients: ").append(e.getMessage());
        }

        displayArea.setText(string_build.toString());
    }   }
