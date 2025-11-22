package pkg29076.q9;

public class Baggage extends Ticket {
    private double w, fee;

    public Baggage() {
    }

    public Baggage(int id, String c, String u, String n, String a, String e, String fn, String d, String t, String pn,
            String ps, String na, int sn, String st, String tn, double pr, double we, double f) {
        super(id, c, u, n, a, e, fn, d, t, pn, ps, na, sn, st, tn, pr);
        setW(we);
        setFee(f);
    }

    public void setW(double we) {
        if (we >= 0)
            this.w = we;
    }

    public double getW() {
        return w;
    }

    public void setFee(double f) {
        if (f >= 0)
            this.fee = f;
    }

    public double getFee() {
        return fee;
    }
}