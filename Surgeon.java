
package HospitalManagementSystem;

import java .util.ArrayList;
//Inherits from medicalStaff implements Prescribable  and operable
public class Surgeon extends MedicalStaff implements Prescribable , Operable {
     //Surgeon attributes
  private String surgeryType;
private int operatingRoom;
private ArrayList<String> prescriptions;
private ArrayList<String> operations;
//Constructor
    public Surgeon(String staffId, String name, double salary , String surgeryType, int operatingRoom) {
        super(staffId, name, salary);
        this.surgeryType = surgeryType;
        this.operatingRoom = operatingRoom;
        this.prescriptions = new ArrayList<>();
        this.operations = new ArrayList<>();
    }
//get surgery type
    public String getSurgeryType() {
        return surgeryType;
    }
//get the assigned operating room number
    public int getOperatingRoom() {
        return operatingRoom;
    }
    @Override
      //List the surgeon's  duties
   public String getDuties() {
   
   return "Perform surgical operations, prescribe medication, and manage surgical cases.";
   
   }
   
  @Override
  //Add a new Medication  record for specific patient
  public void prescribeMedication(Patient patient, String medication){

 prescriptions.add(medication + " for " + patient.getName());
 }
@Override
//Combine all Prescriptions into single formatted string
  public String getPrescriptions(){
  StringBuilder sb = new StringBuilder();
  for(int i = 0 ; i <  prescriptions.size(); i++){
  sb.append( prescriptions.get(i));
  //add comma separator between items
  if( i <  prescriptions.size() - 1){
  sb.append(", ");
  }
  
  }
  return sb.toString();
        }
  @Override
  //schedule a surgery for a patient on a specific date
  public  void scheduleOperation(Patient patient, String date){

    operations.add("Scheduled: " + patient.getName() + " on " + date);
}
  @Override
  //Log that a surgery has been finished for a patient
 public  void completeOperation(Patient patient){
 
   operations.add("Completed surgery for " + patient.getName());  
 
 }
}
