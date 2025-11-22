package pkg29076.q1;
public class Admission extends Patient {
    private String admissionDate;
    private int roomNumber;
    private double roomCharges;

    public Admission() {}

    public Admission(int id, String cDate, String uDate, String hName, String addr, String hPhone, String hEmail, 
                     String deptName, String deptCode, String docName, String spec, String docEmail, String docPhone,
                     String nurseName, String shift, int years, String pName, int age, String gender, String contact,
                     String admDate, int roomNum, double roomCharges) {
        super(id, cDate, uDate, hName, addr, hPhone, hEmail, deptName, deptCode, docName, spec, docEmail, docPhone, nurseName, shift, years, pName, age, gender, contact);
        this.setAdmissionDate(admDate);
        this.setRoomNumber(roomNum);
        this.setRoomCharges(roomCharges);
    }

    public void setAdmissionDate(String date) {
        if (date != null && !date.isEmpty()) {
            this.admissionDate = date;
        } else {
            System.err.println("ERROR: Date cannot be empty");
        }
    }
    
    public String getAdmissionDate() {
        return this.admissionDate;
    }

    public void setRoomNumber(int room) {
        this.roomNumber = room;
    }
    
    public int getRoomNumber() {
        return this.roomNumber;
    }

    public void setRoomCharges(double charges) {
        if (charges > 0) {
            this.roomCharges = charges;
        } else {
            System.err.println("ERROR: Charges must be > 0");
        }
    }
    
    public double getRoomCharges() {
        return this.roomCharges;
    }
}