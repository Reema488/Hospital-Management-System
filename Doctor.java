
package HospitalManagementSystem;

import java.util.ArrayList;

//Inherits from medicalStaff implements Prescribable 

public class Doctor extends MedicalStaff implements Prescribable {
    
    //Doctor attributes
    private String specialty;
    private int yearsOfExperience;
    private ArrayList<String> prescriptions;

    //Constructor
    public Doctor(String staffId, String name, double salary ,String specialty, int yearsOfExperience) {
        super(staffId, name, salary);//Set basic information in parent class
        this.specialty = specialty;
        this.yearsOfExperience = yearsOfExperience;
      
        this.prescriptions = new ArrayList<>(); //Initialize the list
    }
    //get the specialty
    public String getSpecialty() {
        return specialty;
    }
//get years of experience
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    @Override
    //List the doctor's duties
   public String getDuties() {
   
   return "Diagnose patients, prescribe medication, and provide specialist care.";
   
   }
    @Override
    //Add a new Medication to the doctor's prescription list
 public void prescribeMedication(Patient patient, String medication){

 prescriptions.add(medication + " for " + patient.getName());
 }
    @Override
    //Convert all prescriptions into one single text string
  public String getPrescriptions(){
  StringBuilder sb = new StringBuilder();
  for(int i = 0 ; i <  prescriptions.size(); i++){
  sb.append( prescriptions.get(i));
  //Add a comma between items , but not after the last one
  if( i <  prescriptions.size() - 1){
  sb.append(", ");
  }
  
  
  }
  return sb.toString();
        }   
}
