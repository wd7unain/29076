package pkg29076.q6;

public class Payment extends Loan {
    private double pAmt;
    private String pDate;

    public Payment() {
    }

    public Payment(int id, String c, String u, String n, String co, String a, int an, String at, double b, String cn,
            String e, String p, int ti, String tt, double am, double da, String dd, double wa, String wd, double la,
            double r, double du, double pa, String pd) {
        super(id, c, u, n, co, a, an, at, b, cn, e, p, ti, tt, am, da, dd, wa, wd, la, r, du);
        setPAmt(pa);
        setPDate(pd);
    }

    public void setPAmt(double a) {
        if (a > 0)
            this.pAmt = a;
    }

    public double getPAmt() {
        return pAmt;
    }

    public void setPDate(String d) {
        this.pDate = d;
    }

    public String getPDate() {
        return pDate;
    }
}