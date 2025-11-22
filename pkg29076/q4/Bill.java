package pkg29076.q4;

public class Bill extends Payment {
    private double roomCharge, serviceCharge, total;

    public Bill() {
    }

    public Bill(int id, String c, String u, String n, String a, String p, String e, int rn, String rt, double pr,
            String cn, String ce, String cc, String bd, String ci, String co, String sn, double sco, String m,
            String pd, double rc, double sc) {
        super(id, c, u, n, a, p, e, rn, rt, pr, cn, ce, cc, bd, ci, co, sn, sco, m, pd);
        setRoomCharge(rc);
        setServiceCharge(sc);
    }

    public void setRoomCharge(double c) {
        if (c > 0)
            this.roomCharge = c;
    }

    public double getRoomCharge() {
        return this.roomCharge;
    }

    public void setServiceCharge(double c) {
        if (c > 0)
            this.serviceCharge = c;
    }

    public double getServiceCharge() {
        return this.serviceCharge;
    }

    public void setTotal(double t) {
        this.total = t;
    }

    public double getTotal() {
        return this.total;
    }
}