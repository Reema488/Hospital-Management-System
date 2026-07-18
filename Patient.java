
package HospitalManagementSystem;


public class Patient {
  //patient attributes   
private String patientId;
private String name;
private int age;
private String diagnosis;
//Constructor
    public Patient(String patientId, String name, int age, String diagnosis) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
    }
//get the patient id number
    public String getPatientId() {
        return patientId;
    }
//get the patient name
    public String getName() {
        return name;
    }
//get the patient's age
    public int getAge() {
        return age;
    }
//get the medical diagnosis
    public String getDiagnosis() {
        return diagnosis;
    }
    


}
