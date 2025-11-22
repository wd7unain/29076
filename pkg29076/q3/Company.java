package pkg29076.q3;

import pkg29076.entit.Entity;

public class Company extends Entity {
    private String companyName;
    private String address;
    private String phoneNumber;
    private String email;

    public Company() {
    }

    public Company(int id, String cDate, String uDate, String name, String addr, String phone, String em) {
        super(id, cDate, uDate);
        this.setCompanyName(name);
        this.setAddress(addr);
        this.setPhoneNumber(phone);
        this.setCompanyEmail(em);
    }

    public void setCompanyName(String name) {
        this.companyName = name;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public void setAddress(String a) {
        this.address = a;
    }

    public String getAddress() {
        return this.address;
    }

    public void setPhoneNumber(String p) {
        if (digCount(p) == 10)
            this.phoneNumber = p;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setCompanyEmail(String e) {
        if (e.endsWith("@gmail.com"))
            this.email = e;
    }

    public String getCompanyEmail() {
        return this.email;
    }
}