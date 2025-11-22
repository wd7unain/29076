package pkg29076.q8;

public class Borrow extends Member {
    private String bDate, rDate;

    public Borrow() {
    }

    public Borrow(int id, String c, String u, String n, String p, String l, String sn, String sc, String t, String a,
            String i,
            String mn, int mi, String mp, String bd, String rd) {
        super(id, c, u, n, p, l, sn, sc, t, a, i, mn, mi, mp);
        setBDate(bd);
        setRDate(rd);
    }

    public void setBDate(String d) {
        this.bDate = d;
    }

    public String getBDate() {
        return bDate;
    }

    public void setRDate(String d) {
        this.rDate = d;
    }

    public String getRDate() {
        return rDate;
    }
}