package pkg29076.q9;

public class Payment extends Baggage {
    private String pDate, mode;

    public Payment() {
    }

    public Payment(int id, String c, String u, String n, String a, String e, String fn, String d, String t, String pn,
            String ps, String na, int sn, String st, String tn, double pr, double we, double f, String pd, String mo) {
        super(id, c, u, n, a, e, fn, d, t, pn, ps, na, sn, st, tn, pr, we, f);
        setPDate(pd);
        setMode(mo);
    }

    public void setPDate(String d) {
        this.pDate = d;
    }

    public String getPDate() {
        return pDate;
    }

    public void setMode(String m) {
        this.mode = m;
    }

    public String getMode() {
        return mode;
    }
}