package pkg29076.q7;

public class Payment extends Agreement {
    private double payAmt;
    private String payDate;

    public Payment() {
    }

    public Payment(int id, String c, String u, String n, String l, String p, String an, String e, String li, String co,
            String ty, double pri, String sn, String sc, String bn, String be, String ad, String te, double pa,
            String pd) {
        super(id, c, u, n, l, p, an, e, li, co, ty, pri, sn, sc, bn, be, ad, te);
        setPAmt(pa);
        setPDate(pd);
    }

    public void setPAmt(double a) {
        if (a > 0)
            this.payAmt = a;
    }

    public double getPAmt() {
        return payAmt;
    }

    public void setPDate(String d) {
        this.payDate = d;
    }

    public String getPDate() {
        return payDate;
    }
}