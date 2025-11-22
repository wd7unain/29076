package pkg29076.q3;

public class Department extends Company {
    private String departmentName;
    private String departmentCode;

    public Department() {
    }

    public Department(int id, String cDate, String uDate, String cName, String addr, String phone, String em,
            String dName, String dCode) {
        super(id, cDate, uDate, cName, addr, phone, em);
        this.setDepartmentName(dName);
        this.setDepartmentCode(dCode);
    }

    public void setDepartmentName(String name) {
        this.departmentName = name;
    }

    public String getDepartmentName() {
        return this.departmentName;
    }

    public void setDepartmentCode(String c) {
        if (c.length() >= 3)
            this.departmentCode = c;
    }

    public String getDepartmentCode() {
        return this.departmentCode;
    }
}