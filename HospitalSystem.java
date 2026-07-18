
package HospitalManagementSystem;

import java.util.ArrayList;
public class HospitalSystem {
    
 // Fields (ArrayList for staff , patients , and records)   
 private ArrayList<MedicalStaff> staffList;
 private ArrayList<Patient> patientList;
 private ArrayList<MedicalRecord> records;
 
 //Constructor
 public HospitalSystem(){
 staffList = new ArrayList<>();
 patientList = new ArrayList<>();
 records = new ArrayList<>();
 
 
 }

 public String addDoctor(String staffId, String name, double salary, String specialty, int yearsOfExperience) {
        //Create a new Doctor object using the given parameters.
        Doctor doctor = new Doctor (staffId, name,salary, specialty,yearsOfExperience);
       //Add the created Doctor object to the staff list
       staffList.add(doctor);
       //Return a confirmation message
        return "Doctor " + name + " added successfully."; 
 }
 public String addNurse(String staffId, String name, double salary, String shift, String department) {
        //Create a Nurse object using the given parameters.
        Nurse nurse = new Nurse (staffId,name,salary,shift, department);
         //Add the created Nurse object to the staff list
       staffList.add(nurse);
       //Return a confirmation message
        return "Nurse " + name + " added successfully."; 
       
    }

public String addSurgeon(String staffId, String name, double salary, String surgeryType, int operatingRoom) {
        //Create a Surgeon object using the given parameters.
        Surgeon surgeon = new Surgeon (staffId, name,  salary, surgeryType, operatingRoom);
         //Add the created Surgeon object to the staff list
       staffList.add(surgeon);
       //Return a confirmation message
        return "Surgeon " + name + " added successfully."; 
    }

public String addPatient(String patientId, String name, int age, String diagnosis) {
        //Create a Patient object using the given parameters.
        Patient patient = new Patient (patientId,name,age,diagnosis);
         //Add the created Patient object to the patient list
       patientList.add(patient);
       //Return a confirmation message
        return "Patient " + name + " added successfully."; 
    }

public String assignStaff(String staffId, String patientId, String treatment) {
        //Find the staff member using the given staffId
         MedicalStaff s = findStaffById(staffId);
         //Find the patient using the given patientId
         Patient  p = findPatientById(patientId);
         
         if(s!= null && p!= null){
         //create a new medical record linking staff and patient with the treatment and status "Active"
         MedicalRecord r = new MedicalRecord(s,p,treatment,"Active");
          //Add the created record object to the records list
         records.add(r);
     //Return a confirmation message
        return "Staff " +staffId + " assigned to patient " + p.getName() + " successfully."; 
}
         return"Staff not found";
    }

public String prescribe(String staffId, String patientId, String medication) {
        //Find the staff member using the given staffId
        MedicalStaff s = findStaffById(staffId);
        //Find the patient using the given patientId
         Patient  p = findPatientById(patientId);
            if(s!= null && p!= null){
         //Check if the staff member is allowed to prescribe ( implements Prescribable)
         if( s instanceof Prescribable){
             
          ((Prescribable)s).prescribeMedication(p, medication);
          
         //Determine the type of staff (Surgeon or Doctor) for the message
         String type = (s instanceof Surgeon)? "Surgeon ":"Doctor ";
         
         //Return a success message with staff name,medication,and patient name
         return type + s.getName() + " prescribed " + medication +  " to " + p.getName() + " successfully." ;
         }
            }
         //return an error message if the staff is not authorized the prescribe
     
         
         return "Error: Staff member " + s.getName() + " is not authorized to prescribe medication.";
      
         
       
        
    }
public String scheduleOperation(String staffId, String patientId, String date) {
        //Find the staff member using the given staff Id
        MedicalStaff s = findStaffById(staffId);
        //Find the patient using the given patient Id
         Patient  p = findPatientById(patientId);
         if(s!= null && p!= null){
         //Check if the staff is allowed to perform operation (implements Operable)
         if(s instanceof  Operable ){
         
         
         //Find the medical record linking this staff and patient
         MedicalRecord r = findRecord(staffId,patientId);
         
         //If record exists , update its status to "scheduled"
         if(r!= null){
        (( Operable) s).scheduleOperation(p, date);
         r.setStatus("scheduled");
         //Return confirmation message
         return "Operation scheduled for " + p.getName()+" by Surgeon "+ s.getName() + " on " + date +".";
         }
         else{
         
         return "Error MedicalRecord not found.";
         }
         }
           //Return error if staff is not authorized
         return "Error: Staff member " + s.getName() + " is not authorized to schedule operations."; 
         }
         return"Staff not found";
    }
public String completeOperation(String staffId, String patientId) {
       //Find the staff member using the given staff Id
        MedicalStaff s = findStaffById(staffId);
        //Find the patient using the given patient Id
         Patient  p = findPatientById(patientId);
         
         if(s!= null && p!= null){
         //Check if the staff is allowed to complete operation (implements Operable)
         if(s instanceof  Operable ){
         
         
         //Find the medical record linking this staff and patient
         MedicalRecord r = findRecord(staffId,patientId);
         
         // Check if the record exists 
         if(r!= null){
        (( Operable) s).completeOperation(p);
        //update its status to "completed"
         r.setStatus("Completed");
         //Return success message
         return "Operation for " + p.getName()+" by Surgeon "+ s.getName()+ " completed successfully.";
         }
        
         //Return error if record not found
         return "Error: Record not found.";
        
         }
           //Return error if staff is not authorized
         return "Error: Staff member " + s.getName() + " is not authorized to completed operations."; 
         }
         return"Staff not found";
}


    public String printAllStaff() {
          //Return a formatted table of all registered staffs.
        StringBuilder sb = new StringBuilder("===============================================================\n"); 
        sb.append(String.format("%-10s %-20s %-10s %-15s\n", "ID","Name" ,"Type","Salary"));
        sb.append("===============================================================\n");
        
        for(MedicalStaff s : staffList){
        
        String type;
        
        if(s instanceof Doctor){
        Doctor d = (Doctor)s;
        type = "Doctor";
        
        sb.append(String.format("%-10s %-20s %-10s $%-14.2f\n", s.getStaffId(),s.getName(),type,s.getSalary()));
        
        sb.append("   Specialty: ").append(d.getSpecialty()).append(" | Experience: ").append(d.getYearsOfExperience()).append(" years\n");
        
        }
        else if (s instanceof Nurse){
        Nurse n =(Nurse) s ;
        type = "Nurse";
        
        sb.append(String.format("%-10s %-20s %-10s $%-14.2f\n", s.getStaffId(),s.getName(),type,s.getSalary()));
        
        sb.append("   Shift: ").append(n.getShift()).append(" | Department: ").append(n.getDepartment()).append("\n");
        
        
        }
        else if (s instanceof Surgeon){
        Surgeon sur = (Surgeon)s;
        type = "Surgeon";
        
        sb.append(String.format("%-10s %-20s %-10s $%-14.2f\n", s.getStaffId(),s.getName(),type,s.getSalary()));
        
         sb.append("   SurgeryType: ").append(sur.getSurgeryType()).append(" | Operating Room: ").append(sur.getOperatingRoom()).append("\n");
        
        }
        
        
        }
        sb.append("===============================================================\n");
        return sb.toString();
    }


    public String printAllPatients() {
        //Creat a StringBuilder for formatted output
         StringBuilder sb = new StringBuilder("===============================================================\n"); 
         
         //Add table header
         sb.append(String.format("%-10s %-20s %-10s %-15s\n", "ID" , "Name" ," Age" ,"Diagnosis" ));
         sb.append("===============================================================\n");
         
         //Loop table all patients
         for(Patient p : patientList){
         //Add patient information
         sb.append(String.format("%-10s %-20s %-10d %-15s\n", p.getPatientId(),p.getName(),p.getAge(),p.getDiagnosis()));
         
         }
         sb.append("===============================================================");
        //Return formatted string 
        return sb.toString(); 
    }


    public String printPatientRecords(String patientId) {
       //Find the patient using ID
       Patient p = findPatientById(patientId);
       
       if( p == null)
          return "Error Patient not found";
       
       //Create StringBuilder with header
       StringBuilder sb = new StringBuilder("\n--------- Medical Records for Patient: " + p.getName() + " (ID: " + patientId +") ---------\n");
       
       //Loop through all medical records
       for( MedicalRecord r : records){
       //Check if record belongs to this patient
       if(r.getPatient().getPatientId().equals(patientId)){
       MedicalStaff s =r.getStaff();
       sb.append("-------------------------------------------------------------\n");
       
      
       sb.append("Staff         : ").append(s.getName()).append(" (ID: ").append(s.getStaffId()).append(")\n");
    
       
       
       String type;
       
     
       if(s instanceof Doctor){
       Doctor d = (Doctor)s;
       type = "Doctor";
       
       sb.append("Staff Type    : ").append(type).append("\n");
       sb.append("Treatment     : ").append(r.getTreatment()).append("\n");
       sb.append("Status        : ").append(r.getStatus()).append("\n");
       
       sb.append("Specialty     : ").append(d.getSpecialty()).append("\nExperience    : ").append(d.getYearsOfExperience()).append(" years\n");
       }else if(s instanceof Nurse){
        Nurse n =(Nurse) s ;
        type = "Nurse";
        
       sb.append("Staff Type    : ").append(type).append("\n");
       sb.append("Treatment     : ").append(r.getTreatment()).append("\n");
       sb.append("Status        : ").append(r.getStatus()).append("\n");
       
       sb.append("Shift         : ").append(n.getShift()).append("\nDepartment    : ").append(n.getDepartment()).append("\n");
       
       }else if(s instanceof Surgeon){
        Surgeon sur = (Surgeon)s;
        type = "Surgeon";
        
       sb.append("Staff Type    : ").append(type).append("\n");
       sb.append("Treatment     : ").append(r.getTreatment()).append("\n");
       sb.append("Status        : ").append(r.getStatus()).append("\n");
       
       sb.append("Surgery Type  : ").append(sur.getSurgeryType()).append("\nOperating Room: ").append(sur.getOperatingRoom()).append("\n");
       } 
       sb.append("Duties        : ").append(s.getDuties()).append("\n");
       sb.append("-------------------------------------------------------------\n");
       }
       
       }
       //Return full records string
       return sb.toString();
    }

    private MedicalStaff findStaffById(String id){
    //Loop through all staff members in the staff list
    for(MedicalStaff s : staffList){
       
     //check if the current staff's ID matches the given ID
    if (s.getStaffId().equals(id)){
        //It found , return the staff object
    return s;
    }
    
    }
    //If no staff member is found , return null
    return null;
    
    }
    private Patient findPatientById(String id){
    //Loop through all patients in the patient  list
    for(Patient p : patientList){
       
     //check if the current patient's ID matches the given ID
    if (p.getPatientId().equals(id)){
        //It found , return the patient object
    return p;
    }
    
    }
    //If no patient is found , return null
    return null;
    
    }
    private   MedicalRecord findRecord(String staffId , String patientId){
    //Loop through records to find matching staff and patient IDs
    for(MedicalRecord r : records){
    if(r.getStaff().getStaffId().equals(staffId) && r.getPatient().getPatientId().equals(patientId)){
    return r;
    }
    }
    // Return null if no record found
    return null;
    
    }
    
}
