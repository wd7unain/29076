package pkg29076.q4;

public class Customer extends Room {
    private String customerName, customerEmail;
    private String contact;

    public Customer() {
    }

    public Customer(int id, String c, String u, String n, String a, String p, String e, int rn, String rt, double pr,
            String cn, String ce, String cc) {
        super(id, c, u, n, a, p, e, rn, rt, pr);
        setCustomerName(cn);
        setCustomerEmail(ce);
        setContactNumber(cc);
    }

    public void setCustomerName(String n) {
        this.customerName = n;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public void setCustomerEmail(String e) {
        if (e.endsWith("@gmail.com"))
            this.customerEmail = e;
    }

    public String getCustomerEmail() {
        return this.customerEmail;
    }

    public void setContactNumber(String c) {
        if (digCount(c) == 10)
            this.contact = c;
    }

    public String getContactNumber() {
        return this.contact;
    }
}