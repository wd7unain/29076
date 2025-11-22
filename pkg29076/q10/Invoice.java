package pkg29076.q10;

public class Invoice extends Shipping {
    private double total;

    public Invoice() {
    }

    public Invoice(int id, String c, String u, String n, String a, String e, String cn, String cc, String pn, String pc,
            double pr, String cun, String cua, String cuc, String od, String oi, String pm, String ps, String sa,
            double sc) {
        super(id, c, u, n, a, e, cn, cc, pn, pc, pr, cun, cua, cuc, od, oi, pm, ps, sa, sc);
    }

    public void setTotal(double t) {
        this.total = t;
    }

    public double getTotal() {
        return total;
    }
}