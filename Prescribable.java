
package HospitalManagementSystem;

//interface for the staff who can prescribe medication
public interface Prescribable {
    //Method to  prescribe medication to a patient
  void prescribeMedication(Patient patient, String medication);
  //Method to retrieve all prescriptions as a string
  String getPrescriptions();
}
