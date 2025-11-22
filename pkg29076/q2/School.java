package pkg29076.q2;
import pkg29076.entit.Entity;

public class School extends Entity {
    private String schoolName;
    private String address;
    private String email;
    private String phoneNumber;

    public School() {}

    public School(int id, String cDate, String uDate, String name, String addr, String email, String phone) {
        super(id, cDate, uDate);
        this.setSchoolName(name);
        this.setAddress(addr);
        this.setSchoolEmail(email);
        this.setPhoneNumber(phone);
    }

    public void setSchoolEmail(String email) {
        if (email.endsWith("@gmail.com")) {
            this.email = email;
        } else {
            System.err.println("ERROR : please write the right form");
        }
    }
    
    public String getSchoolEmail() {
        return this.email;
    }

    public void setSchoolName(String name) {
        this.schoolName = name;
    }
    
    public String getSchoolName() {
        return this.schoolName;
    }

    public void setAddress(String addr) {
        this.address = addr;
    }
    
    public String getAddress() {
        return this.address;
    }

    public void setPhoneNumber(String phone) {
        if (digCount(phone) == 10) {
            this.phoneNumber = phone;
        } else {
            System.err.println("ERROR: Phone must be 10 digits");
        }
    }
    
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
}