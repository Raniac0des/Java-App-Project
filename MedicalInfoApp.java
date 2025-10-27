import javax.swing.border.TitledBorder;
import javax.swing.*; 
import java.awt.*; 


public class MedicalInfoApp extends JFrame {
    public MedicalInfoApp() {
        setTitle("Medical Patient Portal App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);

        // Panel setup for the front.
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 248, 255)); 
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        
        JLabel welcome_label = new JLabel("Welcome to the Medical Patient Portal!");
        welcome_label.setFont(new Font("Segoe UI", Font.BOLD, 20));
        welcome_label.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome_label.setForeground(new Color(33, 33, 33));

        // Adding in our custom logo 
        ImageIcon added_image = new ImageIcon("ids401img.webp");
        Image img = added_image.getImage();
        Image resized_image = img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        ImageIcon resized_icon = new ImageIcon(resized_image);
        JLabel logo_label = new JLabel(resized_icon);
        logo_label.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        JButton new_patient_button = new JButton("Submit New Patient Information");
        JButton update_patient_button = new JButton("Update Existing Patient Information");
        JButton assign_doctor_button = new JButton("Choose a Doctor for Your Cause");
        JButton view_patients_button = new JButton("View All Patients");
        JButton clear_patients_button = new JButton("Clear all Patients");
        
        styleButton(view_patients_button);
        styleButton(new_patient_button);
        styleButton(update_patient_button);
        styleButton(assign_doctor_button);
        styleButton(clear_patients_button);

        // Button Actions
        //clear_patients confirms dialog with the user if a clear really wants to take place. If yes, calls the clearAllPatients method
        new_patient_button.addActionListener(e -> new NewPatientForm());
        update_patient_button.addActionListener(e -> new UpdatePatientForm());
        assign_doctor_button.addActionListener(e -> new DoctorChooser().setVisible(true));
        view_patients_button.addActionListener(e -> new PatientInventory().setVisible(true));
        clear_patients_button.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete all patients?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new DataBaseHelper().clearAllPatients();
                JOptionPane.showMessageDialog(null, "All patients have been deleted.");
            }
        });
        
       

        
        panel.add(welcome_label);
        panel.add(Box.createVerticalStrut(20));
        panel.add(logo_label);
        panel.add(Box.createVerticalStrut(20));
        panel.add(new_patient_button);
        panel.add(Box.createVerticalStrut(10));
        panel.add(update_patient_button);
        panel.add(Box.createVerticalStrut(10));
        panel.add(assign_doctor_button);
        panel.add(Box.createVerticalStrut(10));
        panel.add(view_patients_button);
        panel.add(Box.createVerticalStrut(10));
        panel.add(clear_patients_button);
        
       
        add(panel);
        setVisible(true);
    }

    private void styleButton(JButton button) {
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(100, 149, 237));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setMargin(new Insets(10, 20, 10, 20));
    }

    public static void main(String[] args) {
        new MedicalInfoApp();
    }
}



