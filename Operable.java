
package HospitalManagementSystem;

//interface for staff who can perform surgeries
public interface Operable {
    //set a date for a patient's surgery
   void scheduleOperation(Patient patient, String date);
   //Mark a patent's surgery as finished
   void completeOperation(Patient patient);
}
