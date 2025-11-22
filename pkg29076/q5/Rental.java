package pkg29076.q5;

public class Rental extends Customer {
    private String rDate, retDate;
    private int days;

    public Rental() {
    }

    public Rental(int id, String c, String u, String n, String a, String p, String bn, String bc, String vt, String vr,
            double r, String cn, String cl, String cc, String rd, String rtd, int d) {
        super(id, c, u, n, a, p, bn, bc, vt, vr, r, cn, cl, cc);
        setRDate(rd);
        setRetDate(rtd);
        setDays(d);
    }

    public void setRDate(String d) {
        this.rDate = d;
    }

    public String getRDate() {
        return rDate;
    }

    public void setRetDate(String d) {
        this.retDate = d;
    }

    public String getRetDate() {
        return retDate;
    }

    public void setDays(int d) {
        if (d > 0)
            this.days = d;
    }

    public int getDays() {
        return days;
    }
}