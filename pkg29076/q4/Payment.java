package pkg29076.q4;

public class Payment extends Service {
    private String method, payDate;

    public Payment() {
    }

    public Payment(int id, String c, String u, String n, String a, String p, String e, int rn, String rt, double pr,
            String cn, String ce, String cc, String bd, String ci, String co, String sn, double sco, String m,
            String pd) {
        super(id, c, u, n, a, p, e, rn, rt, pr, cn, ce, cc, bd, ci, co, sn, sco);
        setMethod(m);
        setPayDate(pd);
    }

    public void setMethod(String m) {
        this.method = m;
    }

    public String getMethod() {
        return this.method;
    }

    public void setPayDate(String d) {
        this.payDate = d;
    }

    public String getPayDate() {
        return this.payDate;
    }
}