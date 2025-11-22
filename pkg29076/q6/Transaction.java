package pkg29076.q6;

public class Transaction extends Customer {
    private int tid;
    private String tType;
    private double amt;

    public Transaction() {
    }

    public Transaction(int id, String c, String u, String n, String co, String a, int an, String at, double b,
            String cn, String e, String p, int ti, String tt, double am) {
        super(id, c, u, n, co, a, an, at, b, cn, e, p);
        setTid(ti);
        setTType(tt);
        setAmt(am);
    }

    public void setTid(int i) {
        this.tid = i;
    }

    public int getTid() {
        return tid;
    }

    public void setTType(String t) {
        this.tType = t;
    }

    public String getTType() {
        return tType;
    }

    public void setAmt(double a) {
        if (a > 0)
            this.amt = a;
    }

    public double getAmt() {
        return amt;
    }
}