package pkg29076.q8;

public class Fine extends Borrow {
    private double amt;
    private int days;

    public Fine() {
    }

    public Fine(int id, String c, String u, String n, String p, String l, String sn, String sc, String t, String a,
            String i,
            String mn, int mi, String mp, String bd, String rd, double am, int da) {
        super(id, c, u, n, p, l, sn, sc, t, a, i, mn, mi, mp, bd, rd);
        setAmt(am);
        setDays(da);
    }

    public void setAmt(double a) {
        if (a >= 0)
            this.amt = a;
    }

    public double getAmt() {
        return amt;
    }

    public void setDays(int d) {
        if (d >= 0)
            this.days = d;
    }

    public int getDays() {
        return days;
    }
}