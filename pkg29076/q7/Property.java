package pkg29076.q7;

public class Property extends Agent {
    private String code, type;
    private double pr;

    public Property() {
    }

    public Property(int id, String c, String u, String n, String l, String p, String an, String e, String li, String co,
            String ty, double pri) {
        super(id, c, u, n, l, p, an, e, li);
        setCode(co);
        setType(ty);
        setPr(pri);
    }

    public void setCode(String c) {
        this.code = c;
    }

    public String getCode() {
        return code;
    }

    public void setType(String t) {
        this.type = t;
    }

    public String getType() {
        return type;
    }

    public void setPr(double p) {
        if (p > 0)
            this.pr = p;
    }

    public double getPr() {
        return pr;
    }
}