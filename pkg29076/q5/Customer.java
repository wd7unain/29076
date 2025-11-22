package pkg29076.q5;

public class Customer extends Vehicle {
    private String custName, lic;
    private String cont;

    public Customer() {
    }

    public Customer(int id, String c, String u, String n, String a, String p, String bn, String bc, String vt,
            String vr, double r, String cn, String cl, String cc) {
        super(id, c, u, n, a, p, bn, bc, vt, vr, r);
        setCustName(cn);
        setLic(cl);
        setCont(cc);
    }

    public void setCustName(String n) {
        this.custName = n;
    }

    public String getCustName() {
        return custName;
    }

    public void setLic(String l) {
        this.lic = l;
    }

    public String getLic() {
        return lic;
    }

    public void setCont(String c) {
        if (digCount(c) == 10)
            this.cont = c;
    }

    public String getCont() {
        return cont;
    }
}