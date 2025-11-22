package pkg29076.q1;
public class Department extends Hospital {
    private String departmentName;
    private String departmentCode;

    public Department() {}

    public Department(int id, String cDate, String uDate, String hName, String address, String hPhone, String hEmail, String deptName, String deptCode) {
        super(id, cDate, uDate, hName, address, hPhone, hEmail);
        this.setDepartmentName(deptName);
        this.setDepartmentCode(deptCode);
    }

    public void setDepartmentName(String name) {
        this.departmentName = name;
    }
    
    public String getDepartmentName() {
        return this.departmentName;
    }

    public void setDepartmentCode(String code) {
        if (code.length() >= 3 && code.matches("[a-zA-Z0-9]+")) { ///reviiew again an z '+'meen char can be repeat
            this.departmentCode = code;
        } else {
            System.err.println("ERROR: Code must be alphanumeric and >= 3 characters");
        }
    }
    
    public String getDepartmentCode() {
        return this.departmentCode;
    }
}