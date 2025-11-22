package pkg29076.q1;
public class Doctor extends Department {
    private String doctorName;
    private String specialization;
    private String doctorEmail;
    private String doctorPhone; 

    public Doctor() {}

    public Doctor(int id, String cDate, String uDate, String hName, String addr, String hPhone, String hEmail, 
                  String deptName, String deptCode, String docName, String spec, String docEmail, String docPhone) {
        super(id, cDate, uDate, hName, addr, hPhone, hEmail, deptName, deptCode);
        this.setDoctorName(docName);
        this.setSpecialization(spec);
        this.setDoctorEmail(docEmail);
        this.setDoctorPhone(docPhone);
    }

    public void setDoctorName(String name) {
        this.doctorName = name;
    }
    
    public String getDoctorName() {
        return this.doctorName;
    }

    public void setSpecialization(String spec) {
        if (spec != null && !spec.isEmpty()) {
            this.specialization = spec;
        } else {
            System.err.println("ERROR: Specialization cannot be empty");
        }
    }
    
    public String getSpecialization() {
        return this.specialization;
    }

    public void setDoctorEmail(String email) {
        if (email.endsWith("@gmail.com")) {
            this.doctorEmail = email;
        } else {
            System.err.println("ERROR : please write the right form");
        }
    }
    
    public String getDoctorEmail() {
        return this.doctorEmail;
    }

    public void setDoctorPhone(String phone) {
        if (digCount(phone) == 10) {
            this.doctorPhone = phone;
        } else {
            System.err.println("ERROR: Phone number must be exactly 10 digits");
        }
    }
    
    public String getDoctorPhone() {
        return this.doctorPhone;
    }
}