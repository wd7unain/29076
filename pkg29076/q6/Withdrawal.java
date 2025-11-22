package pkg29076.q6;

public class Withdrawal extends Deposit {
    private double wAmt;
    private String wDate;

    public Withdrawal() {
    }

    public Withdrawal(int id, String c, String u, String n, String co, String a, int an, String at, double b, String cn,
            String e, String p, int ti, String tt, double am, double da, String dd, double wa, String wd) {
        super(id, c, u, n, co, a, an, at, b, cn, e, p, ti, tt, am, da, dd);
        setWAmt(wa);
        setWDate(wd);
    }

    public void setWAmt(double a) {
        if (a > 0)
            this.wAmt = a;
    }

    public double getWAmt() {
        return wAmt;
    }

    public void setWDate(String d) {
        this.wDate = d;
    }

    public String getWDate() {
        return wDate;
    }
}