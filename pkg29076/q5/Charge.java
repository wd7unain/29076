package pkg29076.q5;

public class Charge extends Rental {
    private double rentC, pen;

    public Charge() {
    }

    public Charge(int id, String c, String u, String n, String a, String p, String bn, String bc, String vt, String vr,
            double r, String cn, String cl, String cc, String rd, String rtd, int d, double rc, double pe) {
        super(id, c, u, n, a, p, bn, bc, vt, vr, r, cn, cl, cc, rd, rtd, d);
        setRentC(rc);
        setPen(pe);
    }

    public void setRentC(double c) {
        if (c >= 0)
            this.rentC = c;
    }

    public double getRentC() {
        return rentC;
    }

    public void setPen(double p) {
        if (p >= 0)
            this.pen = p;
    }

    public double getPen() {
        return pen;
    }
}