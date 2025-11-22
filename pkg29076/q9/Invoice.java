package pkg29076.q9;

public class Invoice extends Payment {
    private double total;

    public Invoice() {
    }

    public Invoice(int id, String c, String u, String n, String a, String e, String fn, String d, String t, String pn,
            String ps, String na, int sn, String st, String tn, double pr, double we, double f, String pd, String mo) {
        super(id, c, u, n, a, e, fn, d, t, pn, ps, na, sn, st, tn, pr, we, f, pd, mo);
    }

    public void setTotal(double t) {
        this.total = t;
    }

    public double getTotal() {
        return total;
    }
}