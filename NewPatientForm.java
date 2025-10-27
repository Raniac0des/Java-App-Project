
	import javax.swing.*;
	import java.awt.*;

	public class NewPatientForm extends JFrame {
	    public NewPatientForm() {
	        setTitle("Enter Your New Patient Information");
	        setSize(400, 400);
	        setLocationRelativeTo(null);
	        
	        //Input fields for all of the data users will enter. 
	        JLabel id_label = new JLabel("ID: ");
	        JTextField id_field = new JTextField(10);
	        
	        JLabel name_label = new JLabel("Name: ");
	        JTextField name_field = new JTextField(20);

	        JLabel age_label = new JLabel("Age: ");
	        JTextField age_field = new JTextField(10);

	        JLabel allergies_label = new JLabel("Allergies: ");
	        JTextField allergies_field = new JTextField(20);

	        JLabel medications_label = new JLabel("Medications: ");
	        JTextField medications_field = new JTextField(20);

	        JLabel conditions_label = new JLabel("Conditions: ");
	        JTextField conditions_field = new JTextField(20);

	        JButton submit_button = new JButton("Submit");
	        
	       
	        submit_button.addActionListener(e -> {
	        	String id = id_field.getText().trim();
	        	DataBaseHelper db = new DataBaseHelper();
	        	
	        	//Here is the logic for if an ID is in use, that same ID cannot be used again. We call the method made in dbhelper.
	        	if (db.doesPatientExist(id)) {
	        	    JOptionPane.showMessageDialog(this, "That ID is already in use. Please choose a different one.");
	        	    return;
	        	}
	        	
	        	//Gather all the values and create our new patient
	            String name = name_field.getText();
	            int age = Integer.parseInt(age_field.getText());
	            String allergies = allergies_field.getText();
	            String medications = medications_field.getText();
	            String conditions = conditions_field.getText();

	            Patient patient = new Patient(id, name, age, allergies, medications, conditions);
	            db.insertPatient(patient);

	            JOptionPane.showMessageDialog(this, "New patient info submitted successfully.");
	        });
	        
	        //Just the setup of our panel etc.
	        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
	        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
	        panel.add(id_label); panel.add(id_field);
	        panel.add(name_label); panel.add(name_field);
	        panel.add(age_label); panel.add(age_field);
	        panel.add(allergies_label); panel.add(allergies_field);
	        panel.add(medications_label); panel.add(medications_field);
	        panel.add(conditions_label); panel.add(conditions_field);
	        panel.add(new JLabel());
	        panel.add(new JLabel()); panel.add(submit_button);
	        panel.setBackground(new Color(240, 248, 255)); 


	        add(panel);
	        setVisible(true);
	    }
	

	}


