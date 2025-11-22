package pkg29076.q10;

public class Order extends Customer {
    private String oDate, oId;

    public Order() {
    }

    public Order(int id, String c, String u, String n, String a, String e, String cn, String cc, String pn, String pc,
            double pr, String cun, String cua, String cuc, String od, String oi) {
        super(id, c, u, n, a, e, cn, cc, pn, pc, pr, cun, cua, cuc);
        setODate(od);
        setOId(oi);
    }

    public void setODate(String d) {
        this.oDate = d;
    }

    public String getODate() {
        return oDate;
    }

    public void setOId(String i) {
        if (i != null && !i.isEmpty())
            this.oId = i;
    }

    public String getOId() {
        return oId;
    }
}