package pkg29076.q1;
public final class HospitalRecord extends Bill {
    public HospitalRecord() {}

    public HospitalRecord(int id, String cDate, String uDate, String hName, String addr, String hPhone, String hEmail, 
                          String deptName, String deptCode, String docName, String spec, String docEmail, String docPhone,
                          String nurseName, String shift, int years, String pName, int age, String gender, String contact,
                          String admDate, int roomNum, double roomCharges, String diag, String treat, double cost,
                          double docFee, double medCost) {
        super(id, cDate, uDate, hName, addr, hPhone, hEmail, deptName, deptCode, docName, spec, docEmail, docPhone, nurseName, shift, years, pName, age, gender, contact, admDate, roomNum, roomCharges, diag, treat, cost, docFee, medCost);
    }

    public void generateBill() {
        double total = getRoomCharges() + getTreatmentCost() + getDoctorFee() + getMedicineCost();
        setTotalBill(total);
    }

    public void printDetails() {
        
        System.out.println("=== Hospital Record Details ===");
        System.out.println("my student ID: 29076");        
        System.out.println("Created Date: " + getCreatedDate());
        System.out.println("Updated Date: " + getUpdatedDate());
        System.out.println("Hospital: " + getHospitalName());
        System.out.println("Address: " + getAddress());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Email: " + getHospitalEmail());
        System.out.println("Department: " + getDepartmentName() + " (" + getDepartmentCode() + ")");
        System.out.println("Doctor: " + getDoctorName() + " (" + getSpecialization() + ")");
        System.out.println("Doctor Contact: " + getDoctorEmail() + " / " + getDoctorPhone());
        System.out.println("Nurse: " + getNurseName() + " (" + getShift() + ", " + getYearsOfExperience() + " yrs exp)");
        System.out.println("Patient: " + getPatientName() + " | Age: " + getAge() + " | Gender: " + getGender());
        System.out.println("Patient Contact: " + getContactNumber());
        System.out.println("Admission: " + getAdmissionDate() + " | Room: " + getRoomNumber());
        System.out.println("Diagnosis: " + getDiagnosis());
        System.out.println("Treatment: " + getTreatmentGiven());
        System.out.println("--- Charges ---");
        System.out.println("Room: " + getRoomCharges());
        System.out.println("Treatment: " + getTreatmentCost());
        System.out.println("Doctor Fee: " + getDoctorFee());
        System.out.println("Medicine: " + getMedicineCost());
        System.out.println("TOTAL BILL: " + getTotalBill());
    }
}