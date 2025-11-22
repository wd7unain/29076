package pkg29076.q5;

public class Payment extends Charge {
    private String mode, txn;

    public Payment() {
    }

    public Payment(int id, String c, String u, String n, String a, String p, String bn, String bc, String vt, String vr,
            double r, String cn, String cl, String cc, String rd, String rtd, int d, double rc, double pe, String m,
            String t) {
        super(id, c, u, n, a, p, bn, bc, vt, vr, r, cn, cl, cc, rd, rtd, d, rc, pe);
        setMode(m);
        setTxn(t);
    }

    public void setMode(String m) {
        this.mode = m;
    }

    public String getMode() {
        return mode;
    }

    public void setTxn(String t) {
        this.txn = t;
    }

    public String getTxn() {
        return txn;
    }
}