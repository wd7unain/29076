package pkg29076.q3;

public class Employee extends Manager {
    private String employeeName;
    private int employeeId;
    private String designation;
    private String contactNumber;

    public Employee() {
    }

    public Employee(int id, String cDate, String uDate, String cName, String addr, String phone, String em,
            String dName, String dCode, String mName, String mEmail, String mPhone, String eName, int eId, String desig,
            String cont) {
        super(id, cDate, uDate, cName, addr, phone, em, dName, dCode, mName, mEmail, mPhone);
        this.setEmployeeName(eName);
        this.setEmployeeId(eId);
        this.setDesignation(desig);
        this.setContactNumber(cont);
    }

    public void setEmployeeName(String name) {
        this.employeeName = name;
    }

    public String getEmployeeName() {
        return this.employeeName;
    }

    public void setEmployeeId(int id) {
        if (id > 0)
            this.employeeId = id;
    }

    public int getEmployeeId() {
        return this.employeeId;
    }

    public void setDesignation(String d) {
        this.designation = d;
    }

    public String getDesignation() {
        return this.designation;
    }

    public void setContactNumber(String c) {
        if (digCount(c) == 10)
            this.contactNumber = c;
    }

    public String getContactNumber() {
        return this.contactNumber;
    }
}