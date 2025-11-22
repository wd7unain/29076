package pkg29076.q1;
public class Nurse extends Doctor {
    private String nurseName;
    private String shift;
    private int yearsOfExperience;

    public Nurse() {}

    public Nurse(int id, String cDate, String uDate, String hName, String addr, String hPhone, String hEmail, 
                 String deptName, String deptCode, String docName, String spec, String docEmail, String docPhone,
                 String nurseName, String shift, int years) {
        super(id, cDate, uDate, hName, addr, hPhone, hEmail, deptName, deptCode, docName, spec, docEmail, docPhone);
        this.setNurseName(nurseName);
        this.setShift(shift);
        this.setYearsOfExperience(years);
    }

    public void setNurseName(String name) {
        this.nurseName = name;
    }
    
    public String getNurseName() {
        return this.nurseName;
    }

    public void setShift(String shift) {
        if (shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")) {
            this.shift = shift;
        } else {
            System.err.println("ERROR: Shift must be 'Day' or 'Night'");
        }
    }
    
    public String getShift() {
        return this.shift;
    }

    public void setYearsOfExperience(int years) {
        if (years >= 0) {
            this.yearsOfExperience = years;
        } else {
            System.err.println("ERROR: Experience must be >= 0");
        }
    }
    
    public int getYearsOfExperience() {
        return this.yearsOfExperience;
    }
}