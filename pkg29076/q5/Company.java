package pkg29076.q5;

import pkg29076.entit.Entity;

public class Company extends Entity {
    private String name, addr;
    private String phone;

    public Company() {
    }

    public Company(int id, String c, String u, String n, String a, String p) {
        super(id, c, u);
        setName(n);
        setAddr(a);
        setPhone(p);
    }

    public void setName(String n) {
        this.name = n;
    }

    public String getName() {
        return name;
    }

    public void setAddr(String a) {
        this.addr = a;
    }

    public String getAddr() {
        return addr;
    }

    public void setPhone(String p) {
        if (digCount(p) == 10)
            this.phone = p;
    }

    public String getPhone() {
        return phone;
    }
}