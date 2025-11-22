package pkg29076.q7;

public class Seller extends Property {
    private String sName;
    private String sCont;

    public Seller() {
    }

    public Seller(int id, String c, String u, String n, String l, String p, String an, String e, String li, String co,
            String ty, double pri, String sn, String sc) {
        super(id, c, u, n, l, p, an, e, li, co, ty, pri);
        setSName(sn);
        setSCont(sc);
    }

    public void setSName(String n) {
        this.sName = n;
    }

    public String getSName() {
        return sName;
    }

    public void setSCont(String c) {
        if (digCount(c) == 10)
            this.sCont = c;
    }

    public String getSCont() {
        return sCont;
    }
}