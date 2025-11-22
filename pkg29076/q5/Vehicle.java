package pkg29076.q5;

public class Vehicle extends Branch {
    private String type, reg;
    private double rate;

    public Vehicle() {
    }

    public Vehicle(int id, String c, String u, String n, String a, String p, String bn, String bc, String vt, String vr,
            double r) {
        super(id, c, u, n, a, p, bn, bc);
        setType(vt);
        setReg(vr);
        setRate(r);
    }

    public void setType(String t) {
        this.type = t;
    }

    public String getType() {
        return type;
    }

    public void setReg(String r) {
        this.reg = r;
    }

    public String getReg() {
        return reg;
    }

    public void setRate(double r) {
        if (r > 0)
            this.rate = r;
    }

    public double getRate() {
        return rate;
    }
}