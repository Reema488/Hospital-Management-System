
package HospitalManagementSystem;

//Abstact base class for all staff mumbers
public abstract class MedicalStaff {
     //MedicalStaff attributes
    private String staffId;
    private String name;
    private double salary;
//Constructor
    public MedicalStaff(String staffId, String name, double salary) {
        this.staffId = staffId;
        this.name = name;
        this.salary = salary;
    }
//get the staff's ID
    public String getStaffId() {
        return staffId;
    }
//get the staff's name
    public String getName() {
        return name;
    }
//get the staff's salary
    public double getSalary() {
        return salary;
    }
    //Abstract method: Each specific staff type must define its own duties
    public abstract String getDuties();
    
   
    
}
