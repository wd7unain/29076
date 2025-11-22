package pkg29076.q5;

public class Invoice extends Payment {
    private double total;

    public Invoice() {
    }

    public Invoice(int id, String c, String u, String n, String a, String p, String bn, String bc, String vt, String vr,
            double r, String cn, String cl, String cc, String rd, String rtd, int d, double rc, double pe, String m,
            String t) {
        super(id, c, u, n, a, p, bn, bc, vt, vr, r, cn, cl, cc, rd, rtd, d, rc, pe, m, t);
    }

    public void setTotal(double t) {
        this.total = t;
    }

    public double getTotal() {
        return total;
    }
}