package pkg29076.q7;

public class Commission extends Payment {
    private double rate, comm;

    public Commission() {
    }

    public Commission(int id, String c, String u, String n, String l, String p, String an, String e, String li,
            String co, String ty, double pri, String sn, String sc, String bn, String be, String ad, String te,
            double pa, String pd, double r) {
        super(id, c, u, n, l, p, an, e, li, co, ty, pri, sn, sc, bn, be, ad, te, pa, pd);
        setRate(r);
    }

    public void setRate(double r) {
        if (r >= 0)
            this.rate = r;
    }

    public double getRate() {
        return rate;
    }

    public void setComm(double c) {
        this.comm = c;
    }

    public double getComm() {
        return comm;
    }
}