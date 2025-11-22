package pkg29076.q5;

public class Branch extends Company {
    private String bName, code;

    public Branch() {
    }

    public Branch(int id, String c, String u, String n, String a, String p, String bn, String bc) {
        super(id, c, u, n, a, p);
        setBName(bn);
        setCode(bc);
    }

    public void setBName(String n) {
        this.bName = n;
    }

    public String getBName() {
        return bName;
    }

    public void setCode(String c) {
        if (c.length() >= 3)
            this.code = c;
    }

    public String getCode() {
        return code;
    }
}