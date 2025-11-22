package pkg29076.q10;

public class Shipping extends Payment {
    private String sAddr;
    private double sCost;

    public Shipping() {
    }

    public Shipping(int id, String c, String u, String n, String a, String e, String cn, String cc, String pn,
            String pc, double pr, String cun, String cua, String cuc, String od, String oi, String pm, String ps,
            String sa, double sc) {
        super(id, c, u, n, a, e, cn, cc, pn, pc, pr, cun, cua, cuc, od, oi, pm, ps);
        setSAddr(sa);
        setSCost(sc);
    }

    public void setSAddr(String a) {
        this.sAddr = a;
    }

    public String getSAddr() {
        return sAddr;
    }

    public void setSCost(double c) {
        if (c >= 0)
            this.sCost = c;
    }

    public double getSCost() {
        return sCost;
    }
}