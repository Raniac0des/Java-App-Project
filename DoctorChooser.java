import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class DoctorChooser extends JFrame {
    private String[] doctor_names = {"Dr. Smith (Cardiologist)", "Dr. Johnson (Pediatrician)", "Dr. Lee (General Practitioner)"};
    private String[] patient_ids;
    private String current_patient_id = "";
    private String current_patient_name = "";
    private String assigned_doctor = "";

    private JLabel status_label;
    private JTextArea display_area;
    private JTextField patient_id_field;
    private JPanel doctor_panel;
    private JPanel main_panel;
    
    //Constructor that sets up the gui and loads the patients ids. 
    public DoctorChooser() {
        setTitle("Patient Doctor Selection");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        
        patient_ids = loadPatientIdsFromDatabase();

        main_panel = new JPanel(new BorderLayout());
        setContentPane(main_panel);

        JPanel input_panel = new JPanel(new FlowLayout());
        input_panel.add(new JLabel("Enter Patient ID:"));
        patient_id_field = new JTextField(10);
        input_panel.add(patient_id_field);
        main_panel.add(input_panel, BorderLayout.NORTH);

        display_area = new JTextArea();
        display_area.setEditable(false);
        display_area.setBackground(new Color(240, 248, 255)); 
        main_panel.add(new JScrollPane(display_area), BorderLayout.CENTER);

        doctor_panel = new JPanel();
        doctor_panel.setLayout(new GridLayout(0, 1, 10, 10)); 

        status_label = new JLabel("Enter your patient ID and press Enter.", SwingConstants.CENTER);
        status_label.setForeground(Color.BLACK);
        main_panel.add(status_label, BorderLayout.SOUTH);

        patient_id_field.addActionListener(e -> handlePatientIdInput());
    }

    //I believe we are not using this to handle patients anymore, as this was ID's with letters.
    //I believe we have a new system to show if ID is in use or valid.
    private void handlePatientIdInput() {
    	current_patient_id = patient_id_field.getText().trim().toUpperCase();
        boolean valid = false;
        for (String id : patient_ids) {
            if (id != null && id.equals(current_patient_id)) {
                valid = true;
                current_patient_name = id;
                break;
            }
        }

        if (valid) {
            showDoctorButtons();
        } else {
            hideDoctorButtons();
            status_label.setText("This ID is invalid");
            display_area.setText("");
        }
    }
    
    
    //Displaying our doctor selection buttons. Creates a button for each doctor added.
	private void showDoctorButtons() {
        if (main_panel.getComponentCount() > 2) {
            main_panel.remove(2); 
        }

        doctor_panel = new JPanel();
        doctor_panel.setLayout(new GridLayout(0, 1, 10, 10));

        for (int i = 0; i < doctor_names.length; i++) {
            final int index = i;
            JButton button = new JButton(doctor_names[i]);
            button.setPreferredSize(new Dimension(300, 40));
            button.setBackground(new Color(100, 149, 237)); 
            button.setForeground(Color.BLACK);
            button.setFocusPainted(false);
            button.addActionListener(e -> selectDoctor(index));
            doctor_panel.add(button);
        }

        main_panel.add(doctor_panel, BorderLayout.PAGE_END);
        status_label.setText("Patient: " + current_patient_name + " - Please select a doctor");
        display_area.setText("Welcome " + current_patient_name + "!\n\nAvailable doctors:");

        revalidate();
        repaint();
    }
	
	//Needed to hide our panel, and resets our layout
    private void hideDoctorButtons() {
        if (main_panel.getComponentCount() > 2) {
            main_panel.remove(2);
            revalidate();
            repaint();
        }
    }
    
    
    //Handles doctor selection, 
    private void selectDoctor(int index) {
        assigned_doctor = doctor_names[index];
        display_area.setText("Patient: " + current_patient_name +
                "\n\nYour selected doctor: " + assigned_doctor +
                "\n\nAppointment booked successfully!");
        status_label.setText("Thank you! Your doctor has been selected.");
        hideDoctorButtons();
        patient_id_field.setText("");
    }

   //Loads valid patient IDS from the database. 
    private String[] loadPatientIdsFromDatabase() {
        ArrayList<String> id_number = new ArrayList<>();
        try (Connection connect = new DataBaseHelper().getConnection();
             PreparedStatement statement = connect.prepareStatement("SELECT id FROM patients");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                id_number.add(result.getString("id"));
            }
        } catch (SQLException e) {
            System.out.println("Error loading patient IDs: " + e.getMessage());
        }
        return id_number.toArray(new String[0]);
    }
    
    
}