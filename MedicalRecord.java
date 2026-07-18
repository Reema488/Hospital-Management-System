
package HospitalManagementSystem;


public class MedicalRecord {
  //MedicalRecord attributes   
 private MedicalStaff staff;   
 private Patient  patient  ;
 private String treatment;
 private String status;
//Constructor
    public MedicalRecord(MedicalStaff staff, Patient patient, String treatment, String status) {
        this.staff = staff;
        this.patient = patient;
        this.treatment = treatment;
        this.status = status;
    }
// get the staff member assigned to this record
    public MedicalStaff getStaff() {
        return staff;
    }
// get the patient assigned to this record
    public Patient getPatient() {
        return patient;
    }
//get the description of the treatment provided
    public String getTreatment() {
        return treatment;
    }
//get the current status
    public String getStatus() {
        return status;
    }
//Update the status to a new value
    public void setStatus(String status) {
        this.status = status;
    }

   
 
 
}
