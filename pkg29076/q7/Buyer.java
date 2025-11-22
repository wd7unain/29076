package pkg29076.q7;

public class Buyer extends Seller {
    private String bName, bEm;

    public Buyer() {
    }

    public Buyer(int id, String c, String u, String n, String l, String p, String an, String e, String li, String co,
            String ty, double pri, String sn, String sc, String bn, String be) {
        super(id, c, u, n, l, p, an, e, li, co, ty, pri, sn, sc);
        setBName(bn);
        setBEm(be);
    }

    public void setBName(String n) {
        this.bName = n;
    }

    public String getBName() {
        return bName;
    }

    public void setBEm(String e) {
        if (e.endsWith("@gmail.com"))
            this.bEm = e;
    }

    public String getBEm() {
        return bEm;
    }
}