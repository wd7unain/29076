package pkg29076.q6;

public class Account extends Bank {
    private int accNum;
    private String type;
    private double bal;

    public Account() {
    }

    public Account(int id, String c, String u, String n, String co, String a, int an, String at, double b) {
        super(id, c, u, n, co, a);
        setAccNum(an);
        setType(at);
        setBal(b);
    }

    public void setAccNum(int n) {
        this.accNum = n;
    }

    public int getAccNum() {
        return accNum;
    }

    public void setType(String t) {
        this.type = t;
    }

    public String getType() {
        return type;
    }

    public void setBal(double b) {
        if (b >= 0)
            this.bal = b;
    }

    public double getBal() {
        return bal;
    }
}