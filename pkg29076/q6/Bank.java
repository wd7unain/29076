package pkg29076.q6;

import pkg29076.entit.Entity;

public class Bank extends Entity {
    private String name, code, addr;

    public Bank() {
    }

    public Bank(int id, String c, String u, String n, String co, String a) {
        super(id, c, u);
        setName(n);
        setCode(co);
        setAddr(a);
    }

    public void setName(String n) {
        this.name = n;
    }

    public String getName() {
        return name;
    }

    public void setCode(String c) {
        if (c.length() >= 3)
            this.code = c;
    }

    public String getCode() {
        return code;
    }

    public void setAddr(String a) {
        this.addr = a;
    }

    public String getAddr() {
        return addr;
    }
}