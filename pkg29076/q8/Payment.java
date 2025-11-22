package pkg29076.q8;

public class Payment extends Fine {
    private String pDate, mode;

    public Payment() {
    }

    public Payment(int id, String c, String u, String n, String p, String l, String sn, String sc, String t, String a,
            String i,
            String mn, int mi, String mp, String bd, String rd, double am, int da, String pd, String mo) {
        super(id, c, u, n, p, l, sn, sc, t, a, i, mn, mi, mp, bd, rd, am, da);
        setPDate(pd);
        setMode(mo);
    }

    public void setPDate(String d) {
        this.pDate = d;
    }

    public String getPDate() {
        return pDate;
    }

    public void setMode(String m) {
        this.mode = m;
    }

    public String getMode() {
        return mode;
    }
}