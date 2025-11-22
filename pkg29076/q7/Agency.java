package pkg29076.q7;

import pkg29076.entit.Entity;

public class Agency extends Entity {
    private String agencyName;
    private String phone;

    public Agency() {
    }

    public Agency(int id, String c, String u, String n, String l, String p) {
        super(id, c, u);
        setName(n);
        setLoc(l);
        setPh(p);
    }

    public void setName(String n) {
        this.agencyName = n;
    }

    public String getName() {
        return agencyName;
    }

    public void setLoc(String l) {
        this.loc = l;
    }

    private String loc;

    public String getLoc() {
        return loc;
    }

    public void setPh(String p) {
        if (digCount(p) == 10)
            this.phone = p;
    }

    public String getPh() {
        return phone;
    }
}