package pkg29076.q1;
public class Patient extends Nurse {
    private String patientName;
    private int age;
    private String gender;
    private String contactNumber; 

    public Patient() {}

    public Patient(int id, String cDate, String uDate, String hName, String addr, String hPhone, String hEmail, 
                   String deptName, String deptCode, String docName, String spec, String docEmail, String docPhone,
                   String nurseName, String shift, int years, String pName, int age, String gender, String contact) {
        super(id, cDate, uDate, hName, addr, hPhone, hEmail, deptName, deptCode, docName, spec, docEmail, docPhone, nurseName, shift, years);
        this.setPatientName(pName);
        this.setAge(age);
        this.setGender(gender);
        this.setContactNumber(contact);
    }

    public void setPatientName(String name) {
        this.patientName = name;
    }
    
    public String getPatientName() {
        return this.patientName;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.err.println("ERROR: Age must be > 0");
        }
    }
    
    public int getAge() {
        return this.age;
    }

    public void setGender(String gender) {
        if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other")) {
            this.gender = gender;
        } else {
            System.err.println("ERROR: Gender must be Male, Female, or Other");
        }
    }
    
    public String getGender() {
        return this.gender;
    }

    public void setContactNumber(String contact) {
        if (digCount(contact) == 10) {
            this.contactNumber = contact;
        } else {
            System.err.println("ERROR: Contact number must be 10 digits");
        }
    }
    
    public String getContactNumber() {
        return this.contactNumber;
    }
}