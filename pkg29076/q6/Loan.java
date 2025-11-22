package pkg29076.q6;

public class Loan extends Withdrawal {
    private double lAmt, rate, dur;

    public Loan() {
    }

    public Loan(int id, String c, String u, String n, String co, String a, int an, String at, double b, String cn,
            String e, String p, int ti, String tt, double am, double da, String dd, double wa, String wd, double la,
            double r, double du) {
        super(id, c, u, n, co, a, an, at, b, cn, e, p, ti, tt, am, da, dd, wa, wd);
        setLAmt(la);
        setRate(r);
        setDur(du);
    }

    public void setLAmt(double a) {
        if (a > 0)
            this.lAmt = a;
    }

    public double getLAmt() {
        return lAmt;
    }

    public void setRate(double r) {
        if (r > 0)
            this.rate = r;
    }

    public double getRate() {
        return rate;
    }

    public void setDur(double d) {
        if (d > 0)
            this.dur = d;
    }

    public double getDur() {
        return dur;
    }
}