package pkg29076.q8;

import pkg29076.entit.Entity;

public class Library extends Entity {
    private String libraryName;
    private String phone;
    private String Loc;

    public Library() {
    }

    public Library(int id, String c, String u, String n, String p, String l) {
        super(id, c, u);
        setName(n);
        setPh(p);
        setLoc(l);
    }

    public void setName(String n) {
        this.libraryName = n;
    }

    public String getName() {
        return libraryName;
    }

    public void setPh(String p) {
        if (digCount(p) == 10)
            this.phone = p;
    }

    public String getPh() {
        return phone;
    }

    public String getLoc() {
        return Loc;
    }

    public void setLoc(String loc) {
        Loc = loc;
    }

}