package pkg29076.q3;

public class Allowance extends Attendance {
    private double housing;
    private double transport;

    public Allowance() {
    }

    public Allowance(int id, String cDate, String uDate, String cName, String addr, String phone, String em,
            String dName, String dCode, String mName, String mEmail, String mPhone, String eName, int eId, String desig,
            String cont, int tDays, int pDays, int lDays, double h, double t) {
        super(id, cDate, uDate, cName, addr, phone, em, dName, dCode, mName, mEmail, mPhone, eName, eId, desig, cont,
                tDays, pDays, lDays);
        this.setHousing(h);
        this.setTransport(t);
    }

    public void setHousing(double h) {
        if (h >= 0)
            this.housing = h;
    }

    public double getHousing() {
        return this.housing;
    }

    public void setTransport(double t) {
        if (t >= 0)
            this.transport = t;
    }

    public double getTransport() {
        return this.transport;
    }
}