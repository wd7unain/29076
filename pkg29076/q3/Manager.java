package pkg29076.q3;

public class Manager extends Department {
    private String managerName;
    private String managerEmail;
    private String managerPhone;

    public Manager() {
    }

    public Manager(int id, String cDate, String uDate, String cName, String addr, String phone, String em, String dName,
            String dCode, String mName, String mEmail, String mPhone) {
        super(id, cDate, uDate, cName, addr, phone, em, dName, dCode);
        this.setManagerName(mName);
        this.setManagerEmail(mEmail);
        this.setManagerPhone(mPhone);
    }

    public void setManagerName(String name) {
        this.managerName = name;
    }

    public String getManagerName() {
        return this.managerName;
    }

    public void setManagerEmail(String e) {
        if (e.endsWith("@gmail.com"))
            this.managerEmail = e;
    }

    public String getManagerEmail() {
        return this.managerEmail;
    }

    public void setManagerPhone(String p) {
        if (digCount(p) == 10)
            this.managerPhone = p;
    }

    public String getManagerPhone() {
        return this.managerPhone;
    }
}