package pkg29076.q7;

public class Agreement extends Buyer {
    private String aDate, term;

    public Agreement() {
    }

    public Agreement(int id, String c, String u, String n, String l, String p, String an, String e, String li,
            String co, String ty, double pri, String sn, String sc, String bn, String be, String ad, String te) {
        super(id, c, u, n, l, p, an, e, li, co, ty, pri, sn, sc, bn, be);
        setADate(ad);
        setTerm(te);
    }

    public void setADate(String d) {
        this.aDate = d;
    }

    public String getADate() {
        return aDate;
    }

    public void setTerm(String t) {
        this.term = t;
    }

    public String getTerm() {
        return term;
    }
}