package pkg29076.q10;

public class Payment extends Order {
    private String method, status;

    public Payment() {
    }

    public Payment(int id, String c, String u, String n, String a, String e, String cn, String cc, String pn, String pc,
            double pr, String cun, String cua, String cuc, String od, String oi, String pm, String ps) {
        super(id, c, u, n, a, e, cn, cc, pn, pc, pr, cun, cua, cuc, od, oi);
        setMethod(pm);
        setStatus(ps);
    }

    public void setMethod(String m) {
        this.method = m;
    }

    public String getMethod() {
        return method;
    }

    public void setStatus(String s) {
        this.status = s;
    }

    public String getStatus() {
        return status;
    }
}