package pkg29076.q7;

public class Agent extends Agency {
    private String agName, em, lic;

    public Agent() {
    }

    public Agent(int id, String c, String u, String n, String l, String p, String an, String e, String li) {
        super(id, c, u, n, l, p);
        setAgName(an);
        setEm(e);
        setLic(li);
    }

    public void setAgName(String n) {
        this.agName = n;
    }

    public String getAgName() {
        return agName;
    }

    public void setEm(String e) {
        if (e.endsWith("@gmail.com"))
            this.em = e;
    }

    public String getEm() {
        return em;
    }

    public void setLic(String l) {
        this.lic = l;
    }

    public String getLic() {
        return lic;
    }
}