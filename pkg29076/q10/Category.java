package pkg29076.q10;

public class Category extends Store {
    private String cName, cCode;

    public Category() {
    }

    public Category(int id, String c, String u, String n, String a, String e, String cn, String cc) {
        super(id, c, u, n, a, e);
        setCName(cn);
        setCCode(cc);
    }

    public void setCName(String n) {
        this.cName = n;
    }

    public String getCName() {
        return cName;
    }

    public void setCCode(String c) {
        if (c.length() >= 3)
            this.cCode = c;
    }

    public String getCCode() {
        return cCode;
    }
}