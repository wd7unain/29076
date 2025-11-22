package pkg29076.q10;

import pkg29076.entit.Entity;

public class Store extends Entity {
    private String name, addr, em;

    public Store() {
    }

    public Store(int id, String c, String u, String n, String a, String e) {
        super(id, c, u);
        setName(n);
        setAddr(a);
        setEm(e);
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

    public void setEm(String e) {
        if (e.endsWith("@gmail.com"))
            this.em = e;
    }

    public String getEm() {
        return em;
    }
}