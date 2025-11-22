package pkg29076.q1;
import pkg29076.entit.Entity;

public class Hospital extends Entity {
    private String hospitalName;
    private String address;
    private String phoneNumber; 
    private String email;

    public Hospital() {}

    public Hospital(int id, String cDate, String uDate, String name, String address, String phone, String email) {
        super(id, cDate, uDate);
        this.setHospitalName(name);
        this.setAddress(address);
        this.setPhoneNumber(phone);
        this.setHospitalEmail(email);
    }

    public void setHospitalEmail(String email) {
        if (email.endsWith("@gmail.com")) {
            this.email = email;
        } else {
            System.err.println("ERROR : please write the right form");
        }
    }
    
    public String getHospitalEmail() {
        return this.email;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (digCount(phoneNumber) == 10) {
            this.phoneNumber = phoneNumber;
        } else {
            System.err.println("ERROR: Phone number must be exactly 10 digits");
        }
    }
    
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setHospitalName(String name) {
        this.hospitalName = name;
    }
    
    public String getHospitalName() {
        return this.hospitalName;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getAddress() {
        return this.address;
    }
}