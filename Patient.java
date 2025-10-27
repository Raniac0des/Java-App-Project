	
public class Patient {
		private String id; 
		private String name; 
		private int age; 
		private String allergies; 
		private String medications; 
		private String conditions; 
	 	  
	    //Constructor for patient object.
		public Patient(String id, String name, int age, String allergies, String medications, String conditions) {
				this.id = id; 
				this.name = name; 
				this.age = age; 
				this.allergies = allergies; 
				this.medications = medications; 
				this.conditions = conditions; 
		} 

	   //Getters to individual characteristics.
		public String getName() {return name;} 
		public int getAge() { return age;} 
		public String getAllergies() { return allergies;} 
		public String getMedications() { return medications;}
		public String getConditions() { return conditions;}
		public String getId() { return id; }
	
	
}
