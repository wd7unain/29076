package pkg29076.q8;

public class Section extends Library {
    private String sName, code;

    public Section() {
    }

    public Section(int id, String c, String u, String n, String p,String l, String sn, String sc) {
        super(id, c, u, n, p,l);
        setSName(sn);
        setCode(sc);
    }

    public void setSName(String n) {
        this.sName = n;
    }

    public String getSName() {
        return sName;
    }

    public void setCode(String c) {
        if (c.length() >= 3)
            this.code = c;
    }

    public String getCode() {
        return code;
    }
}