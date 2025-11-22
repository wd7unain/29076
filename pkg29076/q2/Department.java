package pkg29076.q2;
public class Department extends School {
    private String departmentName;
    private String departmentCode;

    public Department() {}

    public Department(int id, String cDate, String uDate, String sName, String sAddr, String sEmail, String sPhone, String dName, String dCode) {
        super(id, cDate, uDate, sName, sAddr, sEmail, sPhone);
        this.setDepartmentName(dName);
        this.setDepartmentCode(dCode);
    }

    public void setDepartmentName(String name) {
        this.departmentName = name;
    }
    
    public String getDepartmentName() {
        return this.departmentName;
    }

    public void setDepartmentCode(String code) {
        if(code.length()>=3 && code.matches("[a-zA-Z0-9]+")) {
            this.departmentCode = code;
        } else {
            System.err.println("ERROR: Code >= 3 chars");
        }
    }
    
    public String getDepartmentCode() {
        return this.departmentCode;
    }
}