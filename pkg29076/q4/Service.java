package pkg29076.q4;

public class Service extends Booking {
    private String serviceName;
    private double cost;

    public Service() {
    }

    public Service(int id, String c, String u, String n, String a, String p, String e, int rn, String rt, double pr,
            String cn, String ce, String cc, String bd, String ci, String co, String sn, double sco) {
        super(id, c, u, n, a, p, e, rn, rt, pr, cn, ce, cc, bd, ci, co);
        setServiceName(sn);
        setCost(sco);
    }

    public void setServiceName(String n) {
        this.serviceName = n;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public void setCost(double c) {
        if (c > 0)
            this.cost = c;
    }

    public double getCost() {
        return this.cost;
    }
}