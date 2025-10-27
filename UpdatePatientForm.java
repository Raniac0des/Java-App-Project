


	import javax.swing.*;
	import java.awt.*;

//Here we take the ID from the user, input our drop down of which field to update, etc. 
	
	public class UpdatePatientForm extends JFrame {
	    public UpdatePatientForm() {
	        setTitle("Update Patient Info");
	        setSize(400, 300);
	        setLocationRelativeTo(null);

	        JLabel id_label = new JLabel("Patient ID:");
	        JTextField id_field = new JTextField(10);

	        JLabel field_label = new JLabel("Choose an option to update:");
	        String[] options = {"Name", "Age", "Allergies", "Medications", "Conditions"};
	        JComboBox<String> field_dropdown = new JComboBox<>(options);

	        JLabel value_label = new JLabel("Please type in the new change:");
	        JTextField new_value_field = new JTextField(20);
	        
	        JButton update_button = new JButton("Update Info");

	        
	        update_button.addActionListener(e -> {
	            int id = Integer.parseInt(id_field.getText());
	            String field = field_dropdown.getSelectedItem().toString().toLowerCase();
	            String new_value = new_value_field.getText();

	            
	            DataBaseHelper db = new DataBaseHelper();
	            db.updatePatientField(id, field, new_value);

	            JOptionPane.showMessageDialog(this, "Patient information has been successfully updated!");
	        });

	        //Sets up our panel and formats etc. 
	        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
	        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
	        panel.add(id_label); panel.add(id_field);
	        panel.add(field_label); panel.add(field_dropdown);
	        panel.add(value_label); panel.add(new_value_field);
	        panel.add(new JLabel()); panel.add(update_button);
	        panel.setBackground(new Color(240, 248, 255)); 


	        add(panel);
	        setVisible(true);
	    }

	}

