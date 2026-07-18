
package HospitalManagementSystem;

//Inherits from medicalStaff
public class Nurse extends MedicalStaff {
     //Nurse attributes
    private String shift;
    private String department;
 //Constructor
    public Nurse( String staffId, String name,double salary , String shift,String department) {
        super(staffId, name, salary);
        this.shift = shift;
        this.department = department;
    }
//get the work shift
    public String getShift() {
        return shift;
    }
// get the department name
    public String getDepartment() {
        return department;
    }
    
    @Override
    //List the nurse's duties
  public String getDuties() {
  
  return "Provide patient care, assist medical staff, and monitor patient conditions.";
  } 
    
    
}
